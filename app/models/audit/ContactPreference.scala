/*
 * Copyright 2026 HM Revenue & Customs
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package models.audit

import play.api.libs.json.{Format, JsError, JsResult, JsString, JsSuccess, JsValue}

enum ContactPreference:
  case Post, Email

object ContactPreference {
  given Format[ContactPreference] = new Format[ContactPreference] {
    def reads(json: JsValue): JsResult[ContactPreference] = json match {
      case JsString("Post")  => JsSuccess(Post)
      case JsString("Email") => JsSuccess(Email)
      case _                 => JsError("Invalid Actions")
    }

    def writes(contactPreference: ContactPreference): JsValue = JsString(contactPreference.toString)
  }
}
