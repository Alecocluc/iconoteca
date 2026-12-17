package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ContactEmergency: ImageVector
    get() {
        if (_ContactEmergency != null) {
            return _ContactEmergency!!
        }
        _ContactEmergency = ImageVector.Builder(
            name = "ContactEmergency",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(-1f, 840f)
                lineTo(-1f, 120f)
                lineTo(960f, 120f)
                lineTo(960f, 840f)
                lineTo(-1f, 840f)
                close()
                moveTo(414f, 525f)
                quadTo(449f, 490f, 449f, 440f)
                quadTo(449f, 390f, 414f, 355f)
                quadTo(379f, 320f, 329f, 320f)
                quadTo(279f, 320f, 244f, 355f)
                quadTo(209f, 390f, 209f, 440f)
                quadTo(209f, 490f, 244f, 525f)
                quadTo(279f, 560f, 329f, 560f)
                quadTo(379f, 560f, 414f, 525f)
                close()
                moveTo(66f, 780f)
                lineTo(591f, 780f)
                quadTo(546f, 711f, 478f, 671f)
                quadTo(410f, 631f, 329f, 631f)
                quadTo(249f, 631f, 179.5f, 671f)
                quadTo(110f, 711f, 66f, 780f)
                close()
                moveTo(700f, 395f)
                lineTo(700f, 450f)
                quadTo(700f, 458f, 706f, 464f)
                quadTo(712f, 470f, 720f, 470f)
                quadTo(728f, 470f, 734f, 464f)
                quadTo(740f, 458f, 740f, 450f)
                lineTo(740f, 395f)
                lineTo(788f, 422f)
                quadTo(795f, 426f, 802.5f, 424.5f)
                quadTo(810f, 423f, 815f, 415f)
                quadTo(820f, 408f, 817.5f, 400.5f)
                quadTo(815f, 393f, 808f, 388f)
                lineTo(760f, 360f)
                lineTo(808f, 332f)
                quadTo(815f, 328f, 817.5f, 320.5f)
                quadTo(820f, 313f, 815f, 305f)
                quadTo(811f, 298f, 803f, 296f)
                quadTo(795f, 294f, 788f, 298f)
                lineTo(740f, 325f)
                lineTo(740f, 270f)
                quadTo(740f, 262f, 734f, 256f)
                quadTo(728f, 250f, 720f, 250f)
                quadTo(712f, 250f, 706f, 256f)
                quadTo(700f, 262f, 700f, 270f)
                lineTo(700f, 325f)
                lineTo(652f, 298f)
                quadTo(645f, 294f, 637.5f, 295.5f)
                quadTo(630f, 297f, 625f, 305f)
                quadTo(620f, 312f, 622.5f, 319.5f)
                quadTo(625f, 327f, 632f, 332f)
                lineTo(680f, 360f)
                lineTo(632f, 388f)
                quadTo(625f, 392f, 622.5f, 399.5f)
                quadTo(620f, 407f, 625f, 415f)
                quadTo(629f, 422f, 637f, 424f)
                quadTo(645f, 426f, 652f, 422f)
                lineTo(700f, 395f)
                close()
            }
        }.build()
        return _ContactEmergency!!
    }

@Suppress("ObjectPropertyName")
private var _ContactEmergency: ImageVector? = null
