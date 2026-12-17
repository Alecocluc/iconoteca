package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.BrightnessAuto: ImageVector
    get() {
        if (_BrightnessAuto != null) {
            return _BrightnessAuto!!
        }
        _BrightnessAuto = ImageVector.Builder(
            name = "BrightnessAuto",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(310f, 655f)
                lineTo(365f, 655f)
                lineTo(402f, 546f)
                lineTo(561f, 546f)
                lineTo(599f, 655f)
                lineTo(652f, 655f)
                lineTo(505f, 263f)
                lineTo(457f, 263f)
                lineTo(310f, 655f)
                close()
                moveTo(417f, 498f)
                lineTo(478f, 335f)
                lineTo(483f, 335f)
                lineTo(545f, 498f)
                lineTo(417f, 498f)
                close()
                moveTo(481f, 931f)
                lineTo(346f, 800f)
                lineTo(160f, 800f)
                lineTo(160f, 614f)
                lineTo(26f, 480f)
                lineTo(160f, 346f)
                lineTo(160f, 160f)
                lineTo(346f, 160f)
                lineTo(481f, 26f)
                lineTo(614f, 160f)
                lineTo(800f, 160f)
                lineTo(800f, 346f)
                lineTo(934f, 480f)
                lineTo(800f, 614f)
                lineTo(800f, 800f)
                lineTo(614f, 800f)
                lineTo(481f, 931f)
                close()
                moveTo(481f, 847f)
                lineTo(589f, 740f)
                lineTo(740f, 740f)
                lineTo(740f, 589f)
                lineTo(849f, 480f)
                lineTo(740f, 371f)
                lineTo(740f, 220f)
                lineTo(589f, 220f)
                lineTo(481f, 111f)
                lineTo(371f, 220f)
                lineTo(220f, 220f)
                lineTo(220f, 371f)
                lineTo(111f, 480f)
                lineTo(220f, 589f)
                lineTo(220f, 740f)
                lineTo(370f, 740f)
                lineTo(481f, 847f)
                close()
                moveTo(481f, 479f)
                close()
            }
        }.build()
        return _BrightnessAuto!!
    }

@Suppress("ObjectPropertyName")
private var _BrightnessAuto: ImageVector? = null
