import { useCallback, useEffect, useState } from 'react';
import { GoogleLogin, googleLogout } from '@react-oauth/google';
import { api } from './api.js';
import CourseForm from './CourseForm.jsx';
import CourseList from './CourseList.jsx';
import Timetable from './Timetable.jsx';

function savedUser() {
  try { return JSON.parse(sessionStorage.getItem('user')); } catch { return null; }
}

export default function App() {
  const [user, setUser] = useState(savedUser);
  const [courses, setCourses] = useState([]);
  const [specialisations, setSpecialisations] = useState([]);
  const [timeSlots, setTimeSlots] = useState([]);
  const [error, setError] = useState('');
  const [draft, setDraft] = useState([]);

  const logout = useCallback((message = '') => {
    googleLogout();
    sessionStorage.removeItem('user');
    setUser(null);
    setError(message);
  }, []);

  const load = useCallback(async () => {
    if (!user) return;
    try {
      const [courseList, specialisationList, slotList] = await Promise.all([
        api('/courses', { token: user.token }),
        api('/specialisations', { token: user.token }),
        api('/time-slots', { token: user.token }),
      ]);
      setCourses(courseList);
      setSpecialisations(specialisationList);
      setTimeSlots(slotList);
      setError('');
    } catch (e) {
      if (e.status === 401) logout(e.message);
      else setError(e.message);
    }
  }, [user, logout]);

  useEffect(() => { load(); }, [load]);

  async function login({ credential }) {
    try {
      const result = await api('/auth/google', { method: 'POST', body: { credential } });
      sessionStorage.setItem('user', JSON.stringify(result));
      setError('');
      setUser(result);
    } catch (e) {
      setError(e.message);
    }
  }

  if (!user) {
    return (
      <main className="login">
        <div className="brand">
          <h1>Academic ERP</h1>
          <p>Plan courses, rooms and prerequisites in one place.</p>
        </div>
        <div className="signin">
          <h2>Sign in</h2>
          <p>Use your employee Google account.</p>
          <GoogleLogin onSuccess={login} onError={() => setError('Google login failed')} />
          {error && <p className="notice error" role="alert">{error}</p>}
        </div>
      </main>
    );
  }

  const isAdmin = user.role === 'ADMIN';

  return (
    <>
      <header className="topbar">
        <strong>Academic ERP</strong>
        <span className="who">{user.name}<span className="role">{isAdmin ? 'Admin' : 'User'}</span></span>
        <button className="ghost" onClick={() => logout()}>Log out</button>
      </header>
      <main className="page">
        <h1>Courses</h1>
        <p className="hint">
          {isAdmin ? 'Create a course and check its place in the week.'
                   : 'You can view courses. Only Admin department employees can create a course.'}
        </p>
        {error && <p className="notice error" role="alert">{error}</p>}
        <div className={isAdmin ? 'workspace' : ''}>
          {isAdmin && (
            <CourseForm token={user.token} courses={courses} specialisations={specialisations}
                        timeSlots={timeSlots} onDraft={setDraft}
                        onCreated={load} onExpired={logout} />
          )}
          <Timetable courses={courses} timeSlots={timeSlots} draft={isAdmin ? draft : []} />
        </div>
        <CourseList courses={courses} />
      </main>
    </>
  );
}
