SELECT cli.nome, tel.numero FROM integracao_consentimento int_cons
INNER JOIN cliente cli
ON int_cons.documento_cliente = cli.documento
INNER JOIN cliente_telefone tel
ON cli.documento = tel.cliente_documento
WHERE 1=1
AND cli.tipo = 'PF'
AND tel.tipo = 'CELULAR'
AND int_cons.data_cadastro between date_add(curdate(), INTERVAL -5 DAY) and curdate();