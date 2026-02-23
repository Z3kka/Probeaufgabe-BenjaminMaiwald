create table versicherungsnehmer
(
    id             BIGSERIAL PRIMARY KEY,
    vorname        varchar(255)     not null,
    nachname       varchar(255)     not null,
    email_adresse  varchar(255)     not null
);

create table hausrat_produkt
(
    id                     BIGSERIAL PRIMARY KEY,
    variante_hausrat       varchar(31)      not null,
    wohnflaeche_qm         integer          not null,
    versicherungssumme     integer          not null,
    versicherungs_datum    date             not null,
    versicherungsnehmer_id bigint           not null,
    constraint fk_hausrat_produkt_versicherungsnehmer
        foreign key (versicherungsnehmer_id) references versicherungsnehmer (id)
);