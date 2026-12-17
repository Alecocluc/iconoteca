package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.FlashOff: ImageVector
    get() {
        if (_FlashOff != null) {
            return _FlashOff!!
        }
        _FlashOff = ImageVector.Builder(
            name = "FlashOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(664f, 140f)
                lineTo(600f, 360f)
                lineTo(674f, 360f)
                quadTo(700.87f, 360f, 713.94f, 384f)
                quadTo(727f, 408f, 711f, 431f)
                lineTo(652f, 516f)
                quadTo(643.57f, 527.05f, 629.79f, 528.53f)
                quadTo(616f, 530f, 606f, 520f)
                quadTo(598f, 512f, 597.5f, 502f)
                quadTo(597f, 492f, 603f, 483f)
                lineTo(646f, 420f)
                lineTo(560f, 420f)
                quadTo(544.55f, 420f, 535.27f, 408f)
                quadTo(526f, 396f, 531f, 382f)
                lineTo(601f, 140f)
                lineTo(310f, 140f)
                quadTo(297.25f, 140f, 288.63f, 131.32f)
                quadTo(280f, 122.65f, 280f, 109.82f)
                quadTo(280f, 97f, 288.63f, 88.5f)
                quadTo(297.25f, 80f, 310f, 80f)
                lineTo(618f, 80f)
                quadTo(641f, 80f, 656f, 98.5f)
                quadTo(671f, 117f, 664f, 140f)
                close()
                moveTo(792f, 877f)
                lineTo(561f, 647f)
                lineTo(441f, 821f)
                quadTo(436f, 828f, 429.5f, 829.5f)
                quadTo(423f, 831f, 416.1f, 828.84f)
                quadTo(409.2f, 826.69f, 404.6f, 821.3f)
                quadTo(400f, 815.91f, 400f, 808f)
                lineTo(400f, 560f)
                lineTo(340f, 560f)
                quadTo(315.25f, 560f, 297.63f, 542.37f)
                quadTo(280f, 524.75f, 280f, 500f)
                lineTo(280f, 366f)
                lineTo(82f, 168f)
                quadTo(73f, 158.93f, 73f, 146.47f)
                quadTo(73f, 134f, 82.05f, 125f)
                quadTo(91.11f, 116f, 103.55f, 116f)
                quadTo(116f, 116f, 125f, 125f)
                lineTo(835f, 835f)
                quadTo(844f, 844f, 844f, 856f)
                quadTo(844f, 868f, 834.95f, 877f)
                quadTo(825.89f, 886f, 813.45f, 886f)
                quadTo(801f, 886f, 792f, 877f)
                close()
                moveTo(463f, 321f)
                close()
            }
        }.build()
        return _FlashOff!!
    }

@Suppress("ObjectPropertyName")
private var _FlashOff: ImageVector? = null
