package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.PhoneLocked: ImageVector
    get() {
        if (_PhoneLocked != null) {
            return _PhoneLocked!!
        }
        _PhoneLocked = ImageVector.Builder(
            name = "PhoneLocked",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(598f, 401f)
                lineTo(598f, 198f)
                lineTo(643f, 198f)
                lineTo(643f, 159f)
                quadTo(643f, 126f, 665f, 103f)
                quadTo(687f, 80f, 719f, 80f)
                quadTo(751f, 80f, 773f, 103f)
                quadTo(795f, 126f, 795f, 159f)
                lineTo(795f, 198f)
                lineTo(840f, 198f)
                lineTo(840f, 401f)
                lineTo(598f, 401f)
                close()
                moveTo(677f, 198f)
                lineTo(762f, 198f)
                lineTo(762f, 159f)
                quadTo(762f, 140f, 749.5f, 127f)
                quadTo(737f, 114f, 720f, 114f)
                quadTo(703f, 114f, 690f, 127f)
                quadTo(677f, 140f, 677f, 159f)
                lineTo(677f, 198f)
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
        return _PhoneLocked!!
    }

@Suppress("ObjectPropertyName")
private var _PhoneLocked: ImageVector? = null
