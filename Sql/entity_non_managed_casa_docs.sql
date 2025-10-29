create table if not exists entity_non_managed_casa_docs(
casa_doc_identifier Integer not null,
ent_non_managed_account_ref_name varchar(255) null,
key_store_on_boarding varchar(255) null,
ent_non_managed_account_table_name varchar(255) null,
unix_loc_account varchar(255) null,
db2_loc_account varchar(255) null,
entity_state varchar(255) null,
constraint entity_non_managed_casa_docs_pk primary key(casa_doc_identifier));