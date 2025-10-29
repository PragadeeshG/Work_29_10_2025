create table if not exists mybatis_non_managed_casa_docs(
mybatis_code_reference varchar(255) not null,
clob_type_handler varchar(255) null,
resultset_handler varchar(255) null,
blob_type_hendler varchar(255) null,
time_to_response varchar(255) null,
resp_status varchar(255) null,
prop_name varchar(255) null,
entity_state varchar(255) null,
constraint mybatis_non_managed_casa_docs_pk primary key(mybatis_code_reference));