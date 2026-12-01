import org.gokb.*
import org.gokb.cred.*
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.test.annotation.Rollback
import org.springframework.transaction.annotation.Transactional

import spock.lang.Specification

@Integration
@Transactional
@Rollback
class TippUpsertServiceSpec extends Specification {

  @Autowired
  TippUpsertService tippUpsertService

  def setup() {
    Org prov = Org.findByName('TippUpsertOrg') ?: new Org(name: 'TippUpsertOrg').save(flush: true , failOnError: true)
    Platform plt = Platform.findByName('TippUpsertPlatform') ?: new Platform(name: 'TippUpsertPlatform', provider: prov).save(flush: true, failOnError: true)
    Package pkg = Package.findByName('TippUpsertPackage') ?: new Package(name: 'TippUpsertPackage', provider: prov, nominalPlatform: plt).save(flush: true, failOnError: true)
    JournalInstance test_ti = JournalInstance.findByName('TippUpsertTitle')

    if (!test_ti) {
      test_ti = new JournalInstance(name: 'TippUpsertTitle').save(flush: true, failOnError: true)

      IdentifierNamespace eissn_ns = IdentifierNamespace.findByValue('eissn')
      Identifier ti_eissn = Identifier.findByValueAndNamespace('1875-4597', eissn_ns)
    }

  }

  def cleanup() {
    TitleInstancePackagePlatform.findByName('TippUpsertTipp1')?.expunge()

    TitleInstancePlatform.executeQuery("select id from TitleInstancePlatform").each {
      TitleInstancePlatform.findById(it).expunge()
    }

    TitleInstance.findByName('TippUpsertTitle')?.expunge()

    Package.findByName('TippUpsertPackage')?.expunge()
    Platform.findByName('TippUpsertPlatform')?.expunge()
    Org.findByName('TippUpsertOrg')?.expunge()
  }

  void "test tiplAwareCreate with existing ti and full info"() {
    given:
    Platform plt = Platform.findByName('TippUpsertPlatform')
    Package pkg = Package.findByName('TippUpsertPackage')
    JournalInstance test_ti = JournalInstance.findByName('TippUpsertTitle')

    Map tipp_info = [
      name: 'TippUpsertTipp1'
      pkg: pkg,
      hostPlatform: plt,
      publicationType: 'Serial',
      status: 'Retired',
      editStatus: 'Checked',
      title: test_ti,
      url: 'https://tippupsertsrv.test/tipp1'
    ]

    when:
    def tipp = tippUpsertService.tiplAwareCreate(tipp_info)

    then:
    tipp != null
    tipp.name == tipp_info.name
    tipp.pkg == tipp_info.pkg_info
    tipp.hostPlatform == tipp_info.hostPlatform
    tipp.title == tipp_info.title
    tipp.url == tipp_info.url
    tipp.publicationType.value == tipp_info.publicationType
    tipp.status.value == tipp_info.status
    tipp.editStatus.value == tipp_info.editStatus

    def tipl = TitleInstancePlatform.findByUrl(tipp_info.url)
    tipl != null
    tipl.title == tipp_info.title
    tipl.hostPlatform == tipp_info.hostPlatform
  }

  void "test tiplAwareCreate with missing ti"() {
    given:
    Platform plt = Platform.findByName('TippUpsertPlatform')
    Package pkg = Package.findByName('TippUpsertPackage')
    JournalInstance test_ti = JournalInstance.findByName('TippUpsertTitle')

    Map tipp_info = [
      name: 'TippUpsertTipp1'
      pkg: pkg,
      hostPlatform: plt,
      publicationType: 'Serial',
      url: 'https://tippupsertsrv.test/tipp1'
    ]

    when:
    def tipp = tippUpsertService.tiplAwareCreate(tipp_info)

    then:
    tipp != null
    tipp.name == tipp_info.name
    tipp.pkg == tipp_info.pkg_info
    tipp.hostPlatform == tipp_info.hostPlatform
    tipp.title == tipp_info.title
    tipp.url == tipp_info.url

    def tipl = TitleInstancePlatform.findByUrl(tipp_info.url)
    tipl == null
  }

  void "test tiplAwareCreate with missing platform"() {
    given:
    Platform plt = Platform.findByName('TippUpsertPlatform')
    Package pkg = Package.findByName('TippUpsertPackage')
    JournalInstance test_ti = JournalInstance.findByName('TippUpsertTitle')

    Map tipp_info = [
      name: 'TippUpsertTipp1'
      pkg: pkg,
      publicationType: 'Serial',
      url: 'https://tippupsertsrv.test/tipp1'
    ]

    when:
    def tipp = tippUpsertService.tiplAwareCreate(tipp_info)

    then:
    tipp == null
  }
}