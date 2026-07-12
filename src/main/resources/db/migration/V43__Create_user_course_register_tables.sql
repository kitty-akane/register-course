create table if not exists user_register
(
    id         uuid not null constraint user_register_pk primary key,
    first_name varchar,
    last_name  varchar,
    email      varchar not null
);

create table if not exists course_register
(
    id         uuid not null constraint course_register_pk primary key,
    title      varchar not null,
    start_date timestamptz,
    end_date   timestamptz
);

create table if not exists register
(
    id              uuid not null constraint register_pk primary key,
    created_at      timestamptz not null,
    register_status varchar not null,
    user_id         uuid constraint register_user_fk references user_register (id),
    course_id       uuid constraint register_course_fk references course_register (id)
);
