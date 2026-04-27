select distinct c.nombre
from btg.cliente c
join btg.inscripcion i on i.id_cliente = c.id
where not exists (
    select 1
    from btg.disponibilidad d
    where d.id_producto = i.id_producto
      and d.id_sucursal not in (
          select v.id_sucursal
          from btg.visitan v
          where v.id_cliente = c.id
      )
);
