package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Podium: ImageVector
    get() {
        if (_Podium != null) {
            return _Podium!!
        }
        _Podium = ImageVector.Builder(
            name = "Podium",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(469.5f, 219.5f)
                quadTo(449f, 240f, 420f, 240f)
                quadTo(407f, 240f, 395.5f, 235.5f)
                quadTo(384f, 231f, 374f, 223f)
                quadTo(347f, 239f, 329f, 264f)
                quadTo(311f, 289f, 310f, 320f)
                lineTo(840f, 320f)
                lineTo(800f, 600f)
                lineTo(626f, 600f)
                lineTo(626f, 540f)
                lineTo(751f, 540f)
                quadTo(757f, 500f, 762.5f, 460f)
                quadTo(768f, 420f, 774f, 380f)
                lineTo(186f, 380f)
                quadTo(192f, 420f, 197.5f, 460f)
                quadTo(203f, 500f, 209f, 540f)
                lineTo(334f, 540f)
                lineTo(334f, 600f)
                lineTo(160f, 600f)
                lineTo(120f, 320f)
                lineTo(250f, 320f)
                quadTo(251f, 271f, 278.5f, 231f)
                quadTo(306f, 191f, 350f, 168f)
                quadTo(351f, 139f, 371f, 119.5f)
                quadTo(391f, 100f, 420f, 100f)
                quadTo(449f, 100f, 469.5f, 120.5f)
                quadTo(490f, 141f, 490f, 170f)
                quadTo(490f, 199f, 469.5f, 219.5f)
                close()
                moveTo(374f, 780f)
                lineTo(586f, 780f)
                lineTo(614f, 500f)
                lineTo(346f, 500f)
                lineTo(374f, 780f)
                close()
                moveTo(320f, 840f)
                lineTo(287f, 506f)
                quadTo(285f, 480f, 303f, 460f)
                quadTo(321f, 440f, 347f, 440f)
                lineTo(613f, 440f)
                quadTo(639f, 440f, 657f, 460f)
                quadTo(675f, 480f, 673f, 506f)
                lineTo(640f, 840f)
                lineTo(320f, 840f)
                close()
            }
        }.build()
        return _Podium!!
    }

@Suppress("ObjectPropertyName")
private var _Podium: ImageVector? = null
