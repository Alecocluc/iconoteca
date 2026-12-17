package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.NightSightAuto: ImageVector
    get() {
        if (_NightSightAuto != null) {
            return _NightSightAuto!!
        }
        _NightSightAuto = ImageVector.Builder(
            name = "NightSightAuto",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(440f, 770f)
                quadTo(499f, 770f, 550.5f, 742.5f)
                quadTo(602f, 715f, 641f, 670f)
                quadTo(512f, 662f, 421f, 574.5f)
                quadTo(330f, 487f, 330f, 360f)
                quadTo(330f, 343f, 332.5f, 325.5f)
                quadTo(335f, 308f, 338f, 291f)
                quadTo(273f, 327f, 231.5f, 387f)
                quadTo(190f, 447f, 190f, 520f)
                quadTo(190f, 624.17f, 262.92f, 697.08f)
                quadTo(335.83f, 770f, 440f, 770f)
                close()
                moveTo(440f, 830f)
                quadTo(311f, 830f, 220.5f, 739.5f)
                quadTo(130f, 649f, 130f, 520f)
                quadTo(130f, 391f, 220.5f, 300.5f)
                quadTo(311f, 210f, 440f, 210f)
                quadTo(414f, 242f, 402f, 280.5f)
                quadTo(390f, 319f, 390f, 360f)
                quadTo(390f, 464.17f, 462.92f, 537.08f)
                quadTo(535.83f, 610f, 640f, 610f)
                quadTo(666f, 610f, 692f, 604.5f)
                quadTo(718f, 599f, 742f, 588f)
                quadTo(718f, 694f, 633.5f, 762f)
                quadTo(549f, 830f, 440f, 830f)
                close()
                moveTo(558f, 436f)
                lineTo(683.54f, 80f)
                lineTo(762f, 80f)
                lineTo(888f, 436f)
                lineTo(816f, 436f)
                lineTo(787.7f, 356f)
                lineTo(658.3f, 356f)
                lineTo(630f, 436f)
                lineTo(558f, 436f)
                close()
                moveTo(674f, 306f)
                lineTo(772f, 306f)
                lineTo(723f, 151f)
                lineTo(674f, 306f)
                close()
                moveTo(421f, 573f)
                close()
            }
        }.build()
        return _NightSightAuto!!
    }

@Suppress("ObjectPropertyName")
private var _NightSightAuto: ImageVector? = null
