package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Joystick: ImageVector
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
                moveTo(225f, 524f)
                lineTo(480f, 671f)
                lineTo(734f, 523f)
                lineTo(510f, 394f)
                lineTo(510f, 540f)
                lineTo(450f, 540f)
                lineTo(450f, 394f)
                lineTo(225f, 524f)
                close()
                moveTo(450f, 325f)
                lineTo(450f, 297f)
                quadTo(407f, 286f, 378.5f, 251.01f)
                quadTo(350f, 216.02f, 350f, 170f)
                quadTo(350f, 116.14f, 388.1f, 78.07f)
                quadTo(426.2f, 40f, 480.1f, 40f)
                quadTo(534f, 40f, 572f, 78.07f)
                quadTo(610f, 116.14f, 610f, 170f)
                quadTo(610f, 216.02f, 581.5f, 251.01f)
                quadTo(553f, 286f, 510f, 297f)
                lineTo(510f, 325f)
                lineTo(810f, 498f)
                quadTo(824.25f, 506.17f, 832.13f, 519.91f)
                quadTo(840f, 533.66f, 840f, 550f)
                lineTo(840f, 650f)
                quadTo(840f, 666.34f, 832.13f, 680.09f)
                quadTo(824.25f, 693.83f, 810f, 702f)
                lineTo(510f, 875f)
                quadTo(495.67f, 883f, 479.84f, 883f)
                quadTo(464f, 883f, 450f, 875f)
                lineTo(150f, 702f)
                quadTo(135.75f, 693.83f, 127.88f, 680.09f)
                quadTo(120f, 666.34f, 120f, 650f)
                lineTo(120f, 550f)
                quadTo(120f, 533.66f, 127.88f, 519.91f)
                quadTo(135.75f, 506.17f, 150f, 498f)
                lineTo(450f, 325f)
                close()
                moveTo(450f, 722f)
                lineTo(180f, 567f)
                lineTo(180f, 650f)
                lineTo(480f, 823f)
                lineTo(780f, 650f)
                lineTo(780f, 566f)
                lineTo(510f, 722f)
                quadTo(495.67f, 730f, 479.84f, 730f)
                quadTo(464f, 730f, 450f, 722f)
                close()
                moveTo(529.5f, 219.62f)
                quadTo(550f, 199.24f, 550f, 170.12f)
                quadTo(550f, 141f, 529.62f, 120.5f)
                quadTo(509.24f, 100f, 480.12f, 100f)
                quadTo(451f, 100f, 430.5f, 120.38f)
                quadTo(410f, 140.76f, 410f, 169.88f)
                quadTo(410f, 199f, 430.38f, 219.5f)
                quadTo(450.76f, 240f, 479.88f, 240f)
                quadTo(509f, 240f, 529.5f, 219.62f)
                close()
                moveTo(480f, 823f)
                close()
            }
        }.build()
        return _Joystick!!
    }

@Suppress("ObjectPropertyName")
private var _Joystick: ImageVector? = null
