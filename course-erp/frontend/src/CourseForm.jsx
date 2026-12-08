import { useEffect, useState } from 'react';
import { api } from './api.js';

const DAYS = ['MONDAY', 'TUESDAY', 'WEDNESDAY', 'THURSDAY', 'FRIDAY', 'SATURDAY'];
const emptySlot = () => ({ key: crypto.randomUUID(), dayOfWeek: 'MONDAY', timeSlot: '', room: '', building: '' });
const emptyForm = () => ({
  courseCode: '', name: '', description: '', credits: '', capacity: '',
  specialisationId: '', schedules: [emptySlot()], prerequisiteIds: [],
});

export default function CourseForm({ token, courses, specialisations, timeSlots, onDraft, onCreated, onExpired }) {
  const [form, setForm] = useState(emptyForm);
  const [errors, setErrors] = useState({});
  const [message, setMessage] = useState(null);
  const [saving, setSaving] = useState(false);

  useEffect(() => { onDraft(form.schedules); }, [form.schedules, onDraft]);

  const set = (field) => (e) => setForm({ ...form, [field]: e.target.value });
  const setSlot = (index, field, value) =>
    setForm({ ...form, schedules: form.schedules.map((s, i) => (i === index ? { ...s, [field]: value } : s)) });
  const togglePrerequisite = (id) =>
    setForm({
      ...form,
      prerequisiteIds: form.prerequisiteIds.includes(id)
        ? form.prerequisiteIds.filter((x) => x !== id)
        : [...form.prerequisiteIds, id],
    });
  const fieldError = (name) => errors[name] && <small className="error">{errors[name]}</small>;

  async function submit(e) {
    e.preventDefault();
    setSaving(true);
    setErrors({});
    setMessage(null);
    const body = {
      ...form,
      credits: form.credits === '' ? null : Number(form.credits),
      capacity: form.capacity === '' ? null : Number(form.capacity),
      specialisationId: form.specialisationId === '' ? null : Number(form.specialisationId),
      schedules: form.schedules.map(({ key, ...s }) => s),
    };
    try {
      const created = await api('/courses', { method: 'POST', token, body });
      setForm(emptyForm());
      setMessage({ ok: true, text: `Course ${created.courseCode} created` });
      await onCreated();
    } catch (err) {
      if (err.status === 401) return onExpired(err.message);
      setErrors(err.fieldErrors ?? {});
      setMessage({ ok: false, text: err.message });
    } finally {
      setSaving(false);
    }
  }

  // noValidate: the server is the single place for validation, so the demo shows its messages.
  return (
    <form className="panel" onSubmit={submit} noValidate>
      <h2>Create a course</h2>

      <div className="pair">
        <label>Course code<input value={form.courseCode} onChange={set('courseCode')} placeholder="CSE513B" />
          {fieldError('courseCode')}</label>
        <label>Course name<input value={form.name} onChange={set('name')} placeholder="Compilers" />
          {fieldError('name')}</label>
      </div>
      <label>Description<textarea value={form.description} onChange={set('description')} />
        {fieldError('description')}</label>
      <div className="pair">
        <label>Credits<input type="number" value={form.credits} onChange={set('credits')} placeholder="1 to 6" />
          {fieldError('credits')}</label>
        <label>Capacity<input type="number" value={form.capacity} onChange={set('capacity')} placeholder="1 to 500" />
          {fieldError('capacity')}</label>
      </div>
      <label>Specialisation
        <select value={form.specialisationId} onChange={set('specialisationId')}>
          <option value="">-- Select --</option>
          {specialisations.map((s) => <option key={s.id} value={s.id}>{s.name}</option>)}
        </select>
        {fieldError('specialisationId')}
      </label>

      <fieldset>
        <legend>Schedule</legend>
        {form.schedules.map((slot, i) => (
          <div key={slot.key}>
            <div className="slot">
              <select aria-label="Day" value={slot.dayOfWeek} onChange={(e) => setSlot(i, 'dayOfWeek', e.target.value)}>
                {DAYS.map((d) => <option key={d}>{d}</option>)}
              </select>
              <select aria-label="Time" value={slot.timeSlot} onChange={(e) => setSlot(i, 'timeSlot', e.target.value)}>
                <option value="">-- Time --</option>
                {timeSlots.map((t) => <option key={t}>{t}</option>)}
              </select>
              <input aria-label="Room" placeholder="Room" value={slot.room}
                     onChange={(e) => setSlot(i, 'room', e.target.value)} />
              <input aria-label="Building" placeholder="Building" value={slot.building}
                     onChange={(e) => setSlot(i, 'building', e.target.value)} />
              <button type="button" className="link" disabled={form.schedules.length === 1}
                      onClick={() => setForm({ ...form, schedules: form.schedules.filter((_, x) => x !== i) })}>
                Remove
              </button>
            </div>
            {['timeSlot', 'room', 'building'].map((f) => <div key={f}>{fieldError(`schedules[${i}].${f}`)}</div>)}
          </div>
        ))}
        <button type="button" className="secondary" onClick={() => setForm({ ...form, schedules: [...form.schedules, emptySlot()] })}>
          Add slot
        </button>
        {fieldError('schedules')}
      </fieldset>

      <fieldset>
        <legend>Prerequisites (optional)</legend>
        {courses.length === 0 && <p>No courses exist.</p>}
        <div className="chips">
        {courses.map((c) => (
          <label key={c.id} className="chip" title={c.name}>
            <input type="checkbox" checked={form.prerequisiteIds.includes(c.id)}
                   onChange={() => togglePrerequisite(c.id)} />
            {c.courseCode} {c.name}
          </label>
        ))}
        </div>
      </fieldset>

      <button type="submit" className="primary" disabled={saving}>{saving ? 'Saving...' : 'Create course'}</button>
      {message && <p className={`notice ${message.ok ? 'success' : 'error'}`} role="status">{message.text}</p>}
    </form>
  );
}
