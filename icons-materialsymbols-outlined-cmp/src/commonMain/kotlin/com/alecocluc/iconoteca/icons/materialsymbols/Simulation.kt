package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Simulation: ImageVector
    get() {
        if (_Simulation != null) {
            return _Simulation!!
        }
        _Simulation = ImageVector.Builder(
            name = "Simulation",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(320f, 680f)
                lineTo(320f, 657f)
                quadTo(320f, 613f, 364f, 586.5f)
                quadTo(408f, 560f, 480f, 560f)
                quadTo(552f, 560f, 596f, 586.5f)
                quadTo(640f, 613f, 640f, 657f)
                lineTo(640f, 680f)
                lineTo(320f, 680f)
                close()
                moveTo(423.5f, 496.5f)
                quadTo(400f, 473f, 400f, 440f)
                quadTo(400f, 407f, 423.5f, 383.5f)
                quadTo(447f, 360f, 480f, 360f)
                quadTo(513f, 360f, 536.5f, 383.5f)
                quadTo(560f, 407f, 560f, 440f)
                quadTo(560f, 473f, 536.5f, 496.5f)
                quadTo(513f, 520f, 480f, 520f)
                quadTo(447f, 520f, 423.5f, 496.5f)
                close()
                moveTo(100f, 355f)
                lineTo(100f, 699f)
                quadTo(111f, 718f, 138.5f, 732f)
                quadTo(166f, 746f, 204f, 754f)
                lineTo(204f, 391f)
                quadTo(172f, 384f, 146f, 375f)
                quadTo(120f, 366f, 100f, 355f)
                close()
                moveTo(860f, 355f)
                quadTo(840f, 366f, 814f, 375f)
                quadTo(788f, 384f, 756f, 391f)
                lineTo(756f, 754f)
                quadTo(794f, 746f, 821f, 732f)
                quadTo(848f, 718f, 860f, 699f)
                lineTo(860f, 355f)
                close()
                moveTo(264f, 827f)
                quadTo(153f, 811f, 96.5f, 779f)
                quadTo(40f, 747f, 40f, 699f)
                lineTo(40f, 275f)
                quadTo(40f, 218f, 151.5f, 189f)
                quadTo(263f, 160f, 480f, 160f)
                quadTo(697f, 160f, 808.5f, 189f)
                quadTo(920f, 218f, 920f, 275f)
                lineTo(920f, 699f)
                quadTo(920f, 747f, 863.5f, 779f)
                quadTo(807f, 811f, 696f, 827f)
                lineTo(696f, 341f)
                quadTo(759f, 330f, 802.5f, 315f)
                quadTo(846f, 300f, 872f, 280f)
                quadTo(823f, 249f, 727f, 234f)
                quadTo(631f, 219f, 480f, 219f)
                quadTo(333f, 219f, 237f, 233.5f)
                quadTo(141f, 248f, 86f, 280f)
                quadTo(109f, 300f, 152f, 315f)
                quadTo(195f, 330f, 264f, 341f)
                lineTo(264f, 827f)
                close()
                moveTo(100f, 355f)
                lineTo(100f, 754f)
                lineTo(100f, 355f)
                close()
                moveTo(860f, 355f)
                lineTo(860f, 754f)
                lineTo(860f, 355f)
                close()
            }
        }.build()
        return _Simulation!!
    }

@Suppress("ObjectPropertyName")
private var _Simulation: ImageVector? = null
