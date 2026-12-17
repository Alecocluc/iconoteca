package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.BatteryAndroidShare: ImageVector
    get() {
        if (_BatteryAndroidShare != null) {
            return _BatteryAndroidShare!!
        }
        _BatteryAndroidShare = ImageVector.Builder(
            name = "BatteryAndroidShare",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(760f, 334f)
                lineTo(906f, 480f)
                lineTo(760f, 626f)
                lineTo(717f, 583f)
                lineTo(791f, 510f)
                lineTo(590f, 510f)
                lineTo(590f, 630f)
                lineTo(530f, 630f)
                lineTo(530f, 450f)
                lineTo(791f, 450f)
                lineTo(718f, 376f)
                lineTo(760f, 334f)
                close()
                moveTo(40f, 720f)
                lineTo(40f, 240f)
                lineTo(772f, 240f)
                lineTo(711f, 300f)
                lineTo(100f, 300f)
                lineTo(100f, 660f)
                lineTo(470f, 660f)
                lineTo(470f, 720f)
                lineTo(40f, 720f)
                close()
                moveTo(100f, 660f)
                lineTo(100f, 300f)
                lineTo(100f, 660f)
                close()
            }
        }.build()
        return _BatteryAndroidShare!!
    }

@Suppress("ObjectPropertyName")
private var _BatteryAndroidShare: ImageVector? = null
