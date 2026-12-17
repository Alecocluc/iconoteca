package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.BatteryAndroidFrameFull: ImageVector
    get() {
        if (_BatteryAndroidFrameFull != null) {
            return _BatteryAndroidFrameFull!!
        }
        _BatteryAndroidFrameFull = ImageVector.Builder(
            name = "BatteryAndroidFrameFull",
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
                lineTo(750f, 240f)
                quadTo(787.5f, 240f, 813.75f, 266.25f)
                quadTo(840f, 292.5f, 840f, 330f)
                lineTo(840f, 630f)
                quadTo(840f, 667.5f, 813.75f, 693.75f)
                quadTo(787.5f, 720f, 750f, 720f)
                lineTo(130f, 720f)
                close()
                moveTo(130f, 660f)
                lineTo(750f, 660f)
                quadTo(762.75f, 660f, 771.38f, 651.37f)
                quadTo(780f, 642.75f, 780f, 630f)
                lineTo(780f, 330f)
                quadTo(780f, 317.25f, 771.38f, 308.62f)
                quadTo(762.75f, 300f, 750f, 300f)
                lineTo(130f, 300f)
                quadTo(117.25f, 300f, 108.63f, 308.62f)
                quadTo(100f, 317.25f, 100f, 330f)
                lineTo(100f, 630f)
                quadTo(100f, 642.75f, 108.63f, 651.37f)
                quadTo(117.25f, 660f, 130f, 660f)
                close()
                moveTo(870f, 573f)
                lineTo(870f, 387f)
                lineTo(890f, 387f)
                quadTo(902f, 387f, 911f, 396f)
                quadTo(920f, 405f, 920f, 417f)
                lineTo(920f, 543f)
                quadTo(920f, 555f, 911f, 564f)
                quadTo(902f, 573f, 890f, 573f)
                lineTo(870f, 573f)
                close()
                moveTo(130f, 600f)
                lineTo(130f, 360f)
                quadTo(130f, 347.25f, 138.63f, 338.62f)
                quadTo(147.25f, 330f, 160f, 330f)
                lineTo(720f, 330f)
                quadTo(732.75f, 330f, 741.38f, 338.62f)
                quadTo(750f, 347.25f, 750f, 360f)
                lineTo(750f, 600f)
                quadTo(750f, 612.75f, 741.38f, 621.37f)
                quadTo(732.75f, 630f, 720f, 630f)
                lineTo(160f, 630f)
                quadTo(147.25f, 630f, 138.63f, 621.37f)
                quadTo(130f, 612.75f, 130f, 600f)
                close()
            }
        }.build()
        return _BatteryAndroidFrameFull!!
    }

@Suppress("ObjectPropertyName")
private var _BatteryAndroidFrameFull: ImageVector? = null
