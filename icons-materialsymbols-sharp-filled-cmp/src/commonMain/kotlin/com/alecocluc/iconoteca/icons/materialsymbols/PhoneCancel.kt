package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.PhoneCancel: ImageVector
    get() {
        if (_PhoneCancel != null) {
            return _PhoneCancel!!
        }
        _PhoneCancel = ImageVector.Builder(
            name = "PhoneCancel",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(631f, 371f)
                lineTo(589f, 329f)
                lineTo(672f, 245f)
                lineTo(589f, 162f)
                lineTo(631f, 120f)
                lineTo(715f, 203f)
                lineTo(798f, 120f)
                lineTo(840f, 162f)
                lineTo(757f, 245f)
                lineTo(840f, 329f)
                lineTo(798f, 371f)
                lineTo(715f, 288f)
                lineTo(631f, 371f)
                close()
                moveTo(780f, 840f)
                quadTo(672f, 840f, 555f, 783.5f)
                quadTo(438f, 727f, 336f, 625f)
                quadTo(233f, 523f, 176.5f, 406f)
                quadTo(120f, 289f, 120f, 180f)
                lineTo(120f, 120f)
                lineTo(335f, 120f)
                lineTo(375f, 309f)
                lineTo(258f, 428f)
                quadTo(286f, 473f, 315.5f, 511.5f)
                quadTo(345f, 550f, 377f, 582f)
                quadTo(413f, 618f, 454f, 649.5f)
                quadTo(495f, 681f, 542f, 707f)
                lineTo(659f, 586f)
                lineTo(840f, 625f)
                lineTo(840f, 840f)
                lineTo(780f, 840f)
                close()
            }
        }.build()
        return _PhoneCancel!!
    }

@Suppress("ObjectPropertyName")
private var _PhoneCancel: ImageVector? = null
