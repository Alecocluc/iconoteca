package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.BatteryAndroidShare: ImageVector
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
                moveTo(130f, 720f)
                quadTo(92.5f, 720f, 66.25f, 693.75f)
                quadTo(40f, 667.5f, 40f, 630f)
                lineTo(40f, 330f)
                quadTo(40f, 292.5f, 66.25f, 266.25f)
                quadTo(92.5f, 240f, 130f, 240f)
                lineTo(681f, 240f)
                quadTo(693.75f, 240f, 702.38f, 248.68f)
                quadTo(711f, 257.35f, 711f, 270.18f)
                quadTo(711f, 283f, 702.38f, 291.5f)
                quadTo(693.75f, 300f, 681f, 300f)
                lineTo(130f, 300f)
                quadTo(117.25f, 300f, 108.63f, 308.62f)
                quadTo(100f, 317.25f, 100f, 330f)
                lineTo(100f, 630f)
                quadTo(100f, 642.75f, 108.63f, 651.37f)
                quadTo(117.25f, 660f, 130f, 660f)
                lineTo(440f, 660f)
                quadTo(452.75f, 660f, 461.38f, 668.68f)
                quadTo(470f, 677.35f, 470f, 690.18f)
                quadTo(470f, 703f, 461.38f, 711.5f)
                quadTo(452.75f, 720f, 440f, 720f)
                lineTo(130f, 720f)
                close()
                moveTo(100f, 660f)
                lineTo(100f, 300f)
                lineTo(100f, 660f)
                close()
                moveTo(581.5f, 621.37f)
                quadTo(590f, 612.75f, 590f, 600f)
                lineTo(590f, 510f)
                lineTo(791f, 510f)
                lineTo(739f, 562f)
                quadTo(730f, 571f, 730f, 583f)
                quadTo(730f, 595f, 739.05f, 604f)
                quadTo(748.11f, 613f, 760.55f, 613f)
                quadTo(773f, 613f, 782f, 604f)
                lineTo(885f, 501f)
                quadTo(894f, 492f, 894f, 480f)
                quadTo(894f, 468f, 885f, 459f)
                lineTo(781f, 355f)
                quadTo(772f, 346f, 760f, 346f)
                quadTo(748f, 346f, 739f, 355f)
                quadTo(730f, 364f, 730.5f, 376f)
                quadTo(731f, 388f, 739f, 397f)
                lineTo(791f, 450f)
                lineTo(590f, 450f)
                quadTo(566f, 450f, 548f, 468f)
                quadTo(530f, 486f, 530f, 510f)
                lineTo(530f, 600f)
                quadTo(530f, 612.75f, 538.68f, 621.37f)
                quadTo(547.35f, 630f, 560.18f, 630f)
                quadTo(573f, 630f, 581.5f, 621.37f)
                close()
            }
        }.build()
        return _BatteryAndroidShare!!
    }

@Suppress("ObjectPropertyName")
private var _BatteryAndroidShare: ImageVector? = null
