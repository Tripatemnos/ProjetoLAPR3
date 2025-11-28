SELECT wt.wtID, wt.OperationType
FROM WorkstationType wt
LEFT JOIN WorkstationTypesOP wto ON wt.wtID = wto.wtID
WHERE wto.opID IS NULL;