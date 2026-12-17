package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.PianoOff: ImageVector
    get() {
        if (_PianoOff != null) {
            return _PianoOff!!
        }
        _PianoOff = ImageVector.Builder(
            name = "PianoOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(813f, 899f)
                lineTo(754f, 840f)
                lineTo(120f, 840f)
                lineTo(120f, 206f)
                lineTo(61f, 147f)
                lineTo(104f, 104f)
                lineTo(856f, 856f)
                lineTo(813f, 899f)
                close()
                moveTo(840f, 754f)
                lineTo(780f, 694f)
                lineTo(780f, 180f)
                lineTo(673f, 180f)
                lineTo(673f, 587f)
                lineTo(533f, 447f)
                lineTo(533f, 180f)
                lineTo(427f, 180f)
                lineTo(427f, 341f)
                lineTo(206f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 754f)
                close()
                moveTo(180f, 780f)
                lineTo(337f, 780f)
                lineTo(337f, 570f)
                lineTo(287f, 570f)
                lineTo(287f, 373f)
                lineTo(180f, 266f)
                lineTo(180f, 780f)
                close()
                moveTo(377f, 780f)
                lineTo(583f, 780f)
                lineTo(583f, 669f)
                lineTo(427f, 513f)
                lineTo(427f, 570f)
                lineTo(377f, 570f)
                lineTo(377f, 780f)
                close()
                moveTo(623f, 780f)
                lineTo(694f, 780f)
                lineTo(623f, 709f)
                lineTo(623f, 780f)
                close()
            }
        }.build()
        return _PianoOff!!
    }

@Suppress("ObjectPropertyName")
private var _PianoOff: ImageVector? = null
