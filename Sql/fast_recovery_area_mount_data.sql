create table if not exists fast_recovery_area_mount_data(
fra_storage_mount_code varchar(255) not null,
fra_storage_mount_name varchar(255) null,
local_methodology varchar(255) null,
trade_methodology varchar(255) null,
short_description varchar(255) null,
multi_fast_recovery_area_mount_option varchar(255) null,
fra_storage_mount_conditions varchar(255) null,
upload_version Integer null,
launch_methodology varchar(255) null,
manage_methodology varchar(255) null,
status varchar(255) null,
constraint fast_recovery_area_mount_data_pk primary key(fra_storage_mount_code));