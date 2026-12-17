package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.ContactEmergency: ImageVector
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
                moveTo(700f, 470f)
                lineTo(740f, 470f)
                lineTo(740f, 395f)
                lineTo(805f, 432f)
                lineTo(825f, 398f)
                lineTo(760f, 360f)
                lineTo(825f, 322f)
                lineTo(805f, 288f)
                lineTo(740f, 325f)
                lineTo(740f, 250f)
                lineTo(700f, 250f)
                lineTo(700f, 325f)
                lineTo(635f, 288f)
                lineTo(615f, 322f)
                lineTo(680f, 360f)
                lineTo(615f, 398f)
                lineTo(635f, 432f)
                lineTo(700f, 395f)
                lineTo(700f, 470f)
                close()
            }
        }.build()
        return _ContactEmergency!!
    }

@Suppress("ObjectPropertyName")
private var _ContactEmergency: ImageVector? = null
