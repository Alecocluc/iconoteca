package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.NightSightMax: ImageVector
    get() {
        if (_NightSightMax != null) {
            return _NightSightMax!!
        }
        _NightSightMax = ImageVector.Builder(
            name = "NightSightMax",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(690f, 430f)
                lineTo(690f, 310f)
                lineTo(570f, 310f)
                lineTo(570f, 250f)
                lineTo(690f, 250f)
                lineTo(690f, 130f)
                lineTo(750f, 130f)
                lineTo(750f, 250f)
                lineTo(870f, 250f)
                lineTo(870f, 310f)
                lineTo(750f, 310f)
                lineTo(750f, 430f)
                lineTo(690f, 430f)
                close()
                moveTo(440.25f, 770f)
                quadTo(496f, 770f, 548f, 743.5f)
                quadTo(600f, 717f, 641f, 670f)
                quadTo(510.38f, 662.25f, 420.19f, 573.63f)
                quadTo(330f, 485f, 330f, 360f)
                quadTo(330f, 348f, 331.5f, 331f)
                quadTo(333f, 314f, 338f, 291f)
                quadTo(272f, 328f, 231f, 388.5f)
                quadTo(190f, 449f, 190f, 520f)
                quadTo(190f, 623f, 263.5f, 696.5f)
                quadTo(337f, 770f, 440.25f, 770f)
                close()
                moveTo(440f, 830f)
                quadTo(311f, 830f, 220.5f, 739.5f)
                quadTo(130f, 649f, 130f, 520f)
                quadTo(130f, 391f, 220.5f, 300.5f)
                quadTo(311f, 210f, 440f, 210f)
                quadTo(417f, 237f, 403.5f, 276.5f)
                quadTo(390f, 316f, 390f, 360f)
                quadTo(390f, 463f, 463.5f, 536.5f)
                quadTo(537f, 610f, 640f, 610f)
                quadTo(668.09f, 610f, 693.54f, 604.5f)
                quadTo(719f, 599f, 742f, 588f)
                quadTo(719f, 692f, 635.5f, 761f)
                quadTo(552f, 830f, 440f, 830f)
                close()
                moveTo(421f, 573f)
                close()
            }
        }.build()
        return _NightSightMax!!
    }

@Suppress("ObjectPropertyName")
private var _NightSightMax: ImageVector? = null
