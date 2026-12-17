package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.BatteryAndroidFrameBolt: ImageVector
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
                moveTo(40f, 720f)
                lineTo(40f, 240f)
                lineTo(747f, 240f)
                lineTo(699f, 300f)
                lineTo(100f, 300f)
                lineTo(100f, 660f)
                lineTo(649f, 660f)
                lineTo(639f, 720f)
                lineTo(40f, 720f)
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
