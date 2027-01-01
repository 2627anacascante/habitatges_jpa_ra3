Per què antiguitat no té columna a la taula? On es calcula, i quin valor tindria si no es calculés?

No te columna perque va cambiant amb els anys, tindria un valor estatic i erroni si no es calculés

Quin SQL genera l'opció 4? Per què no cal cridar cap mètode de l'EntityManager perquè es guardi el canvi?

esborrar un habitatge genera una consulta sql de:
DELETE FROM Habitatge WHERE id = ?;
pues perque am em.remove ja persisteix el canvi, i si esborres el habitatge amb CascadeType.All tambe esborres el certificat 

A l'opció 9, per què cal fer setCertificat(null) abans d'esborrar el certificat? Què passaria si no es fes?

es per desunir les taules @join del 1-1 desde la entitat propietaria Habitatge.java que conte la FK, mentre que la entitat secundaria nomes te la referencia amb mappedBy
