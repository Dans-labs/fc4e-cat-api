-- ------------------------------------------------
-- Version: v1.99
--
-- Description: Update column types and constraints
-- -------------------------------------------------

alter table if exists Comment
   alter column id set data type bigint;

alter table if exists History
   alter column id set data type bigint;

alter table if exists Subject
   alter column id set data type bigint;

alter table if exists Validation
   alter column id set data type bigint;

alter table if exists Validation
   alter column status set data type integer;

alter table if exists p_Criterion
   add constraint UK_58xs35a79eao9r1h27ehvp17k unique (CRI);

alter table if exists p_Principle
   add constraint UK_7ukg7sj1in4djr2yr8hpxcu88 unique (PRI);

alter table if exists Validation
   add constraint UK_ac6rak2aj3frxd1s891x1g6l5 unique (registry_actor_id);
