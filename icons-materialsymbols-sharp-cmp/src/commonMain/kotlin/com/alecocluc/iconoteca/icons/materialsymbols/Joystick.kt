package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Joystick: ImageVector
    get() {
        if (_Joystick != null) {
            return _Joystick!!
        }
        _Joystick = ImageVector.Builder(
            name = "Joystick",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 325f)
                lineTo(450f, 297f)
                quadTo(407f, 286f, 378.5f, 251f)
                quadTo(350f, 216f, 350f, 170f)
                quadTo(350f, 116f, 388f, 78f)
                quadTo(426f, 40f, 480f, 40f)
                quadTo(534f, 40f, 572f, 78f)
                quadTo(610f, 116f, 610f, 170f)
                quadTo(610f, 216f, 581.5f, 251f)
                quadTo(553f, 286f, 510f, 297f)
                lineTo(510f, 325f)
                lineTo(840f, 515f)
                lineTo(840f, 685f)
                lineTo(510f, 875f)
                quadTo(496f, 883f, 480f, 883f)
                quadTo(464f, 883f, 450f, 875f)
                lineTo(120f, 685f)
                lineTo(120f, 515f)
                lineTo(450f, 325f)
                close()
                moveTo(180f, 567f)
                lineTo(180f, 650f)
                lineTo(480f, 823f)
                lineTo(780f, 650f)
                lineTo(780f, 566f)
                lineTo(480f, 740f)
                lineTo(180f, 567f)
                close()
                moveTo(529.5f, 219.5f)
                quadTo(550f, 199f, 550f, 170f)
                quadTo(550f, 141f, 529.5f, 120.5f)
                quadTo(509f, 100f, 480f, 100f)
                quadTo(451f, 100f, 430.5f, 120.5f)
                quadTo(410f, 141f, 410f, 170f)
                quadTo(410f, 199f, 430.5f, 219.5f)
                quadTo(451f, 240f, 480f, 240f)
                quadTo(509f, 240f, 529.5f, 219.5f)
                close()
                moveTo(480f, 823f)
                close()
                moveTo(225f, 524f)
                lineTo(480f, 671f)
                lineTo(734f, 523f)
                lineTo(510f, 394f)
                lineTo(510f, 540f)
                lineTo(450f, 540f)
                lineTo(450f, 394f)
                lineTo(225f, 524f)
                close()
            }
        }.build()
        return _Joystick!!
    }

@Suppress("ObjectPropertyName")
private var _Joystick: ImageVector? = null
