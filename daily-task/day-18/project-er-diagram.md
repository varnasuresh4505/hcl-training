
             +------------------+
             |     SUBJECT      |
             +------------------+
             | PK subject_id    |
             |    subject_name  |
             |    subject_code  |
             +------------------+
                      |
                      | 1
                      |
                      | N
             +------------------+
             |  TIMETABLE_SLOT  |
             +------------------+
             | PK slot_id       |
             | FK subject_id    |
             | FK section_id    |
             | FK room_id       |
             | FK faculty_id    |
             |    day           |
             |    start_time    |
             |    end_time      |
             +------------------+
                |      |      |
                |      |      |
                |      |      +----------------+
                |      |                       |
                |      |                       |
                |      |              +------------------+
                |      |              |      ROOM        |
                |      |              +------------------+
                |      |              | PK room_id       |
                |      |              |    room_name     |
                |      |              |    capacity      |
                |      |              +------------------+
                |      |
                |      +----------------+
                |                       |
                |              +------------------+
                |              |     FACULTY      |
                |              +------------------+
                |              | PK faculty_id    |
                |              |    faculty_name  |
                |              |    department    |
                |              +------------------+
                |
                | 1
                |
                | N
       +------------------+
       |  PERIOD_SESSION  |
       +------------------+
       | PK session_id    |
       | FK slot_id       |
       |    session_date  |
       |    status        |
       +------------------+
                |
                | 1
                |
                | N
       +------------------+
       |    ATTENDANCE    |
       +------------------+
       | PK attendance_id|
       | FK session_id   |
       | FK student_id   |
       |    status       |
       +------------------+
                |
                | N
                |
                | 1
       +------------------+
       |     APP_USER     |
       +------------------+
       | PK user_id       |
       |    name          |
       |    email         |
       |    role          |
       | FK section_id    |
       +------------------+
                |
                | N
                |
                | 1
       +------------------+
       |     SECTION      |
       +------------------+
       | PK section_id    |
       |    section_name  |
       |    department    |
       |    semester      |
       +------------------+


       +------------------+
       |   SUBSTITUTION   |
       +------------------+
       | PK substitution_id|
       | FK slot_id       |
       | FK substitute_   |
       |    faculty_id    |
       |    substitution_ |
       |    date          |
       +------------------+

       +------------------+
       |    CONDONATION   |
       +------------------+
       | PK condonation_id|
       | FK student_id    |
       | FK session_id    |
       |    reason        |
       |    status        |
       +------------------+
