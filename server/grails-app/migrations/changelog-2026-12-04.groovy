databaseChangeLog = {

    changeSet(author: "horn (generated)", id: "1796398405216-3") {
        preConditions(onFail: 'MARK_RAN') {
            not {
                columnExists(columnName: "kbart_retry_after_access_denied", tableName: "org")
            }
        }

        addColumn(tableName: "org") {
            column(name: "kbart_retry_after_access_denied", type: "boolean")
        }
    }
}
