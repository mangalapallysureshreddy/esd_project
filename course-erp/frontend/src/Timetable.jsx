const DAYS = ['MONDAY', 'TUESDAY', 'WEDNESDAY', 'THURSDAY', 'FRIDAY', 'SATURDAY'];

// A weekly view of booked rooms. "draft" holds the slots that are in the form now.
export default function Timetable({ courses, timeSlots, draft = [] }) {
  return (
    <section className="panel timetable">
      <h2>Weekly timetable</h2>
      <p className="hint">Blue classes are booked. Yellow shows your new course.</p>
      <div className="scroll">
        <div className="week">
          <span />
          {DAYS.map((d) => <b key={d}>{d[0] + d.slice(1, 3).toLowerCase()}</b>)}
          {timeSlots.map((time) => [
            <b key={time} className="time">{time.replace('-', ' to ')}</b>,
            ...DAYS.map((day) => {
              const here = (s) => s.dayOfWeek === day && s.timeSlot === time;
              return (
                <div key={day + time} className="cell">
                  {courses.flatMap((c) => c.schedules.filter(here).map((s) => (
                    <span key={c.id + s.room + s.building} className="class"
                          title={`${c.name}, ${s.room} ${s.building}`}>
                      {c.courseCode}<small>{s.room}</small>
                    </span>
                  )))}
                  {draft.filter(here).map((s) => (
                    <span key={s.key} className="class draft">New<small>{s.room}</small></span>
                  ))}
                </div>
              );
            }),
          ])}
        </div>
      </div>
    </section>
  );
}
