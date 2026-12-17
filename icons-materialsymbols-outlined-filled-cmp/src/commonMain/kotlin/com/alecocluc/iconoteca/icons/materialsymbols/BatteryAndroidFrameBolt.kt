package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.BatteryAndroidFrameBolt: ImageVector
    get() {
        if (_BatteryAndroidFrameBolt != null) {
            return _BatteryAndroidFrameBolt!!
        }
        _BatteryAndroidFrameBolt = ImageVector.Builder(
            name = "BatteryAndroidFrameBolt",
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
                lineTo(747f, 240f)
                lineTo(699f, 300f)
                lineTo(130f, 300f)
                quadTo(117.25f, 300f, 108.63f, 308.62f)
                quadTo(100f, 317.25f, 100f, 330f)
                lineTo(100f, 630f)
                quadTo(100f, 642.75f, 108.63f, 651.37f)
                quadTo(117.25f, 660f, 130f, 660f)
                lineTo(649f, 660f)
                lineTo(639f, 720f)
                lineTo(130f, 720f)
                close()
                moveTo(707f, 680f)
                lineTo(735f, 520f)
                lineTo(600f, 520f)
                lineTo(792f, 280f)
                lineTo(813f, 280f)
                lineTo(785f, 440f)
                lineTo(920f, 440f)
                lineTo(728f, 680f)
                lineTo(707f, 680f)
                close()
                moveTo(130f, 630f)
                lineTo(130f, 330f)
                lineTo(675f, 330f)
                lineTo(435f, 630f)
                lineTo(130f, 630f)
                close()
            }
        }.build()
        return _BatteryAndroidFrameBolt!!
    }

@Suppress("ObjectPropertyName")
private var _BatteryAndroidFrameBolt: ImageVector? = null
