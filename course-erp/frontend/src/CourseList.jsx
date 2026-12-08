export default function CourseList({ courses }) {
  return (
    <section className="panel">
      <h2>All courses ({courses.length})</h2>
      <div className="scroll">
        <table>
          <thead>
            <tr><th>Code</th><th>Name</th><th>Credits</th><th>Capacity</th>
                <th>Specialisation</th><th>Schedule</th><th>Prerequisites</th></tr>
          </thead>
          <tbody>
            {courses.map((c) => (
              <tr key={c.id}>
                <td><span className="code">{c.courseCode}</span></td><td>{c.name}</td><td>{c.credits}</td><td>{c.capacity}</td>
                <td>{c.specialisation}</td>
                <td>{c.schedules.map((s) => (
                  <div key={s.dayOfWeek + s.timeSlot}>
                    {s.dayOfWeek.slice(0, 3)} {s.timeSlot}, {s.room} {s.building}
                  </div>
                ))}</td>
                <td>{c.prerequisites.join(', ') || 'None'}</td>
              </tr>
            ))}
          </tbody>
        </table>
      </div>
    </section>
  );
}
