databaseChangeLog = {

    changeSet(author: "horn (generated)", id: "1796398405216-3") {
        addColumn(tableName: "org") {
            column(name: "kbart_retry_after_access_denied", type: "boolean")
        }
    }
}
