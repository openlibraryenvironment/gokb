grails.project.groupId = appName // change this to alter the default package name and Maven publishing destination
grails.mime.file.extensions = true // enables the parsing of file extensions from URLs into the request format
grails.mime.use.accept.header = false
grails.mime.types = [
  all:           '*/*',
  atom:          'application/atom+xml',
  css:           'text/css',
  csv:           'text/csv',
  form:          'application/x-www-form-urlencoded',
  html:          ['text/html','application/xhtml+xml'],
  js:            'text/javascript',
  json:          ['application/json', 'text/json'],
  multipartForm: 'multipart/form-data',
  rss:           'application/rss+xml',
  text:          'text/plain',
  xml:           ['text/xml', 'application/xml']
]

// URL Mapping Cache Max Size, defaults to 5000
//grails.urlmapping.cache.maxsize = 1000

// What URL patterns should be processed by the resources plugin
grails.resources.adhoc.patterns = ['/images/*', '/css/*', '/js/*', '/plugins/*']

// The default codec used to encode data with ${}
grails.views.default.codec = "none" // none, html, base64
grails.views.gsp.encoding = "UTF-8"
grails.converters.encoding = "UTF-8"
// enable Sitemesh preprocessing of GSP pages
grails.views.gsp.sitemesh.preprocess = true
// scaffolding templates configuration
grails.scaffolding.templates.domainSuffix = 'Instance'

grails.plugins.twitterbootstrap.fixtaglib = true

// Set to false to use the new Grails 1.2 JSONBuilder in the render method
grails.json.legacy.builder = false
// enabled native2ascii conversion of i18n properties files
grails.enable.native2ascii = true
// packages to include in Spring bean scanning
grails.spring.bean.packages = []
// whether to disable processing of multi part requests
grails.web.disable.multipart=false

// request parameters to mask when logging exceptions
grails.exceptionresolver.params.exclude = ['password']

// configure auto-caching of queries by default (if false you can cache individual queries with 'cache: true')
grails.hibernate.cache.queries = false

environments {
  development {
    grails.logging.jul.usebridge = true
  }
  production {
    grails.logging.jul.usebridge = false
    // TODO: grails.serverURL = "http://www.changeme.com"
  }
  test {
    grails.serverURL = "http://localhost:$server.port/$appName"
  }
}

// Log directory/created in current working dir if tomcat var not found.
def logWatchFile

// First lets see if we have a log file present.
def base = System.getProperty("catalina.base")
if (base) {
   logWatchFile = new File ("${base}/logs/catalina.out")

   if (!logWatchFile.exists()) {

     // Need to create one in current context.
     base = false;
   }
}

if (!base) {
  logWatchFile = new File("logs/gokb.log")
}

// Log file variable.
def logFile = logWatchFile.canonicalPath

// Also add it as config value too.
log_location = logFile

grails {
  fileViewer {
    locations = ["${logFile}".toString()]
    linesCount = 250
    areDoubleDotsAllowedInFilePath = false
  }
}

validationRules = [
  [ type:'must', rule:'ContainOneOfTheFollowingColumns', colnames:[ 'title.identifier.issn'] ],
  [ type:'must', rule:'ContainOneOfTheFollowingColumns', colnames:[ 'title.identifier.eissn'] ],
  [ type:'must', rule:'ContainOneOfTheFollowingColumns', colnames:[ 'publicationtitle'] ],
  [ type:'must', rule:'ContainOneOfTheFollowingColumns', colnames:[ 'platform.host.name'] ],
  [ type:'must', rule:'ContainOneOfTheFollowingColumns', colnames:[ 'platform.host.url'] ] ,
  [ type:'must', rule:'ContainOneOfTheFollowingColumns', colnames:[ 'org.publisher.name'] ]
]

validation.regex.issn = "^\\d{4}\\-\\d{3}[\\dX]\$"
validation.regex.eissn = "^\\d{4}\\-\\d{3}[\\dX]\$"
validation.regex.isbn = "^(97(8|9))?\\d{9}[\\dX]\$"
validation.regex.uri = "^(f|ht)tp(s?):\\/\\/([a-zA-Z\\d\\-\\.])+(:\\d{1,4})?(\\/[a-zA-Z\\d\\-\\._~\\/\\?\\#\\[\\]@\\!\\%\\:\\\$\\&'\\(\\)\\*\\+,;=]*)?\$"
validation.regex.date = "^[1-9][0-9]{3,3}\\-(0[1-9]|1[0-2])\\-(0[1-9]|[1-2][0-9]|3[0-1])\$"
validation.regex.kbartembargo = "^([RP]\\d+[DMY](;?))+\$"
validation.regex.kbartcoveragedepth = "^(\\Qfulltext\\E|\\Qselected articles\\E|\\Qabstracts\\E)\$"
validation.regex.zdb = "^\\d+\\-[\\dX]\$"

// class_one_cols = [:]
// identifiers.class_ones.each { name ->
//   class_one_cols[name] = "${IngestService.IDENTIFIER_PREFIX}${name}"
// }

grails.gorm.default.constraints = {
  '*'(nullable: true, blank:false)
}

grails.gorm.default.mapping = {
    autowire true
}

grails.gorm.autoFlush=true

//grails.gorm.failOnError=true

permNames = [
  1 : [name:'Read', inst:org.springframework.security.acls.domain.BasePermission.READ],
  2 : [name:'Write', inst:org.springframework.security.acls.domain.BasePermission.WRITE],
  4 : [name:'Create', inst:org.springframework.security.acls.domain.BasePermission.CREATE],
  8 : [name:'Delete', inst:org.springframework.security.acls.domain.BasePermission.DELETE],
  16 : [name:'Administration', inst:org.springframework.security.acls.domain.BasePermission.ADMINISTRATION],
]

grails.plugin.springsecurity.ui.password.minLength = 6
grails.plugin.springsecurity.ui.password.maxLength = 64
grails.plugin.springsecurity.ui.password.validationRegex = '^.*$'

//configure register
grails.plugin.springsecurity.ui.register.emailFrom = "GOKB<no-reply@gokb.org>"
grails.plugin.springsecurity.ui.register.emailSubject = 'Welcome to GOKB'
grails.plugin.springsecurity.ui.register.defaultRoleNames = [
  "ROLE_USER"
]
grails.plugin.springsecurity.ui.register.postRegisterUrl = '/home/index'
// The following 2 entries make the app use basic auth by default
grails.plugin.springsecurity.useBasicAuth = true
grails.plugin.springsecurity.basic.realmName = "gokb"

cosine.good_threshold = 0.75

extensionDownloadUrl = 'https://github.com/k-int/gokb-phase1/wiki/GOKb-Refine-Extensions'

grails.converters.json.circular.reference.behaviour = 'INSERT_NULL'

/**
 * We need to disable springs password encoding as we handle this in our domain model.
 */
grails.plugin.springsecurity.ui.encodePassword = false

apiClasses = [
  "com.k_int.apis.SecurityApi",
  "com.k_int.apis.GrailsDomainHelpersApi"
]

/** Less config **/
/** Config duplicated here and in build.groovy for alternate run paths */
grails.assets.less.compiler = 'less4j'
grails.assets.plugin."twitter-bootstrap".excludes = ["**/*.less"]
grails.assets.plugin."font-awesome-resources".excludes = ["**/*.less"]
grails.assets.plugin."jquery".excludes = ["**", "*.*"]
grails.assets.minifyJs = false

gokb.theme = "yeti"


waiting {
  timeout = 60
  retryInterval = 0.5
}

cache.headers.presets = [
  "none": false,
  "until_changed": [shared:true, validFor: (3600 * 12)] // cache content for 12 hours.
]

globalSearch = [
  'indices'     : ['gokbtitles', 'gokbtipps', 'gokborgs', 'gokbpackages', 'gokbplatforms'],
  'types'       : 'component',
  'typingField' : 'componentType',
  'port'        : 9300
]

searchApi = [
  'path'        : '/',
  'indices'     : ['gokbtitles', 'gokbtipps', 'gokborgs', 'gokbpackages', 'gokbplatforms'],
  'types'       : 'component',
  'typingField' : 'componentType',
  'port'        : 9200
]

// Uncomment and edit the following lines to start using Grails encoding & escaping improvements
// GSP settings
grails {
 views {
  gsp {
    encoding = 'UTF-8'
    htmlcodec = 'xml' // use xml escaping instead of HTML4 escaping
    codecs {
      expression = 'html' // escapes values inside null
      scriptlet = 'none' // escapes output from scriptlets in GSPs
      taglib = 'none' // escapes output from taglibs
      staticparts = 'none' // escapes output from static template parts
    }
  }
  // escapes all not-encoded output at final stage of outputting
//   filteringCodecForContentType {
//   //'text/html' = 'html'
//   }
 }
}

fileViewer.grails.views.gsp.codecs.expression = "none"
