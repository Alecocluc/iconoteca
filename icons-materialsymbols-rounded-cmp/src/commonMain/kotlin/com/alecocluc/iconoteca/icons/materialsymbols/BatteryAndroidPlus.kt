package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.BatteryAndroidPlus: ImageVector
    get() {
        if (_BatteryAndroidPlus != null) {
            return _BatteryAndroidPlus!!
        }
        _BatteryAndroidPlus = ImageVector.Builder(
            name = "BatteryAndroidPlus",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(100f, 660f)
                lineTo(100f, 300f)
                lineTo(100f, 660f)
                close()
                moveTo(130f, 720f)
                quadTo(92.5f, 720f, 66.25f, 693.75f)
                quadTo(40f, 667.5f, 40f, 630f)
                lineTo(40f, 330f)
                quadTo(40f, 292.5f, 66.25f, 266.25f)
                quadTo(92.5f, 240f, 130f, 240f)
                lineTo(640f, 240f)
                quadTo(652.75f, 240f, 661.38f, 248.68f)
                quadTo(670f, 257.35f, 670f, 270.18f)
                quadTo(670f, 283f, 661.38f, 291.5f)
                quadTo(652.75f, 300f, 640f, 300f)
                lineTo(130f, 300f)
                quadTo(117.25f, 300f, 108.63f, 308.62f)
                quadTo(100f, 317.25f, 100f, 330f)
                lineTo(100f, 630f)
                quadTo(100f, 642.75f, 108.63f, 651.37f)
                quadTo(117.25f, 660f, 130f, 660f)
                lineTo(640f, 660f)
                quadTo(652.75f, 660f, 661.38f, 668.68f)
                quadTo(670f, 677.35f, 670f, 690.18f)
                quadTo(670f, 703f, 661.38f, 711.5f)
                quadTo(652.75f, 720f, 640f, 720f)
                lineTo(130f, 720f)
                close()
                moveTo(730f, 510f)
                lineTo(640f, 510f)
                quadTo(627.25f, 510f, 618.63f, 501.32f)
                quadTo(610f, 492.65f, 610f, 479.82f)
                quadTo(610f, 467f, 618.63f, 458.5f)
                quadTo(627.25f, 450f, 640f, 450f)
                lineTo(730f, 450f)
                lineTo(730f, 360f)
                quadTo(730f, 347.25f, 738.68f, 338.62f)
                quadTo(747.35f, 330f, 760.18f, 330f)
                quadTo(773f, 330f, 781.5f, 338.62f)
                quadTo(790f, 347.25f, 790f, 360f)
                lineTo(790f, 450f)
                lineTo(880f, 450f)
                quadTo(892.75f, 450f, 901.38f, 458.68f)
                quadTo(910f, 467.35f, 910f, 480.18f)
                quadTo(910f, 493f, 901.38f, 501.5f)
                quadTo(892.75f, 510f, 880f, 510f)
                lineTo(790f, 510f)
                lineTo(790f, 600f)
                quadTo(790f, 612.75f, 781.32f, 621.37f)
                quadTo(772.65f, 630f, 759.82f, 630f)
                quadTo(747f, 630f, 738.5f, 621.37f)
                quadTo(730f, 612.75f, 730f, 600f)
                lineTo(730f, 510f)
                close()
            }
        }.build()
        return _BatteryAndroidPlus!!
    }

@Suppress("ObjectPropertyName")
private var _BatteryAndroidPlus: ImageVector? = null
