package gokbg3

import grails.testing.gorm.DataTest
import grails.testing.services.ServiceUnitTest

import org.gokb.ClassExaminationService
import org.gokb.cred.ComponentPrice
import org.gokb.cred.RefdataCategory
import org.gokb.cred.RefdataValue

import spock.lang.Specification

class RestMappingServiceSpec extends Specification implements DataTest, ServiceUnitTest<RestMappingService> {

  def setup() {
    mockDomains RefdataCategory, RefdataValue, ComponentPrice
    service.classExaminationService = Stub(ClassExaminationService) {
      deriveCategoryForProperty(_, _) >> 'ComponentPrice.Currency'
    }
  }

  void "test updateAssoc falls back to the category without the class name"() {
    given:
      def category = new RefdataCategory(desc: 'Currency', label: 'Currency').save(failOnError: true)
      def euro = new RefdataValue(value: 'EUR', owner: category).save(failOnError: true)
      def price = new ComponentPrice()

    when:
      service.updateAssoc(price, 'currency', 'EUR')

    then:
      price.currency == euro
  }
}
