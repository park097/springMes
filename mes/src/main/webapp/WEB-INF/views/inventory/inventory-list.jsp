<%@ page contentType="text/html;charset=UTF-8" %>

<html>
<head>

<link href="https://unpkg.com/tabulator-tables@5.5.0/dist/css/tabulator.min.css" rel="stylesheet">
<script src="https://unpkg.com/tabulator-tables@5.5.0/dist/js/tabulator.min.js"></script>

</head>

<body>

<h2>재고 현황</h2>

<div id="inventoryTable"></div>

<script>

fetch("/api/inventories")
.then(res => res.json())
.then(data => {

    new Tabulator("#inventoryTable", {

        data: data,

        layout: "fitColumns",

        columns: [

            {title:"품번", field:"itemCode"},
            {title:"품명", field:"itemName"},
            {title:"창고", field:"warehouseCode"},
            {title:"현재고", field:"qty"},
            {title:"안전재고", field:"safetyStock"},

            {
                title:"부족여부",
                field:"shortageYn",
                formatter:function(cell){

                    if(cell.getValue() === "Y"){
                        return "<span style='color:red'>부족</span>"
                    }

                    return "정상"
                }
            }

        ]

    });

});

</script>

</body>
</html>