package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.BatteryAndroidBolt: ImageVector
    get() {
        if (_BatteryAndroidBolt != null) {
            return _BatteryAndroidBolt!!
        }
        _BatteryAndroidBolt = ImageVector.Builder(
            name = "BatteryAndroidBolt",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(130f, 720f)
                quadTo(92.5f, 720f, 66.25f, 693.75f)
                quadTo(40f, 667.5f, 40f, 630f)
                lineTo(40f, 330f)
                quadTo(40f, 292.5f, 66.25f, 266.25f)
                quadTo(92.5f, 240f, 130f, 240f)
                lineTo(685f, 240f)
                quadTo(700f, 240f, 707.5f, 249.32f)
                quadTo(715f, 258.64f, 715f, 269.82f)
                quadTo(715f, 281f, 707.5f, 290.5f)
                quadTo(700f, 300f, 685f, 300f)
                lineTo(130f, 300f)
                quadTo(117.25f, 300f, 108.63f, 308.62f)
                quadTo(100f, 317.25f, 100f, 330f)
                lineTo(100f, 630f)
                quadTo(100f, 642.75f, 108.63f, 651.37f)
                quadTo(117.25f, 660f, 130f, 660f)
                lineTo(614f, 660f)
                quadTo(629f, 660f, 636.5f, 669.32f)
                quadTo(644f, 678.64f, 644f, 689.82f)
                quadTo(644f, 701f, 636.5f, 710.5f)
                quadTo(629f, 720f, 614f, 720f)
                lineTo(130f, 720f)
                close()
                moveTo(100f, 660f)
                lineTo(100f, 300f)
                lineTo(100f, 660f)
                close()
                moveTo(735f, 520f)
                lineTo(631f, 520f)
                quadTo(621.25f, 520f, 617.13f, 512f)
                quadTo(613f, 504f, 619f, 496f)
                lineTo(801f, 269f)
                quadTo(805f, 264f, 810f, 266.5f)
                quadTo(815f, 269f, 814f, 275f)
                lineTo(785f, 440f)
                lineTo(889f, 440f)
                quadTo(898.75f, 440f, 902.88f, 448f)
                quadTo(907f, 456f, 901f, 464f)
                lineTo(719f, 691f)
                quadTo(715f, 696f, 710f, 693.5f)
                quadTo(705f, 691f, 706f, 685f)
                lineTo(735f, 520f)
                close()
            }
        }.build()
        return _BatteryAndroidBolt!!
    }

@Suppress("ObjectPropertyName")
private var _BatteryAndroidBolt: ImageVector? = null
