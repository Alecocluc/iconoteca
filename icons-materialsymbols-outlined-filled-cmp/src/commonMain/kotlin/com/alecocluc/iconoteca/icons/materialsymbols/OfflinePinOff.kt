package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.OfflinePinOff: ImageVector
    get() {
        if (_OfflinePinOff != null) {
            return _OfflinePinOff!!
        }
        _OfflinePinOff = ImageVector.Builder(
            name = "OfflinePinOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(813f, 899f)
                lineTo(718f, 804f)
                quadTo(666f, 842f, 605f, 861f)
                quadTo(544f, 880f, 480f, 880f)
                quadTo(397f, 880f, 324f, 848.5f)
                quadTo(251f, 817f, 197f, 763f)
                quadTo(143f, 709f, 111.5f, 636f)
                quadTo(80f, 563f, 80f, 480f)
                quadTo(80f, 416f, 99f, 355f)
                quadTo(118f, 294f, 156f, 242f)
                lineTo(61f, 147f)
                lineTo(104f, 104f)
                lineTo(856f, 856f)
                lineTo(813f, 899f)
                close()
                moveTo(320f, 680f)
                lineTo(594f, 680f)
                lineTo(534f, 620f)
                lineTo(320f, 620f)
                lineTo(320f, 680f)
                close()
                moveTo(804f, 718f)
                lineTo(539f, 452f)
                lineTo(661f, 330f)
                lineTo(616f, 285f)
                lineTo(494f, 407f)
                lineTo(242f, 156f)
                quadTo(294f, 118f, 355f, 99f)
                quadTo(416f, 80f, 480f, 80f)
                quadTo(563f, 80f, 636f, 111.5f)
                quadTo(709f, 143f, 763f, 197f)
                quadTo(817f, 251f, 848.5f, 324f)
                quadTo(880f, 397f, 880f, 480f)
                quadTo(880f, 544f, 861f, 605f)
                quadTo(842f, 666f, 804f, 718f)
                close()
            }
        }.build()
        return _OfflinePinOff!!
    }

@Suppress("ObjectPropertyName")
private var _OfflinePinOff: ImageVector? = null
