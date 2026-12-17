package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.BatteryAndroid3: ImageVector
    get() {
        if (_BatteryAndroid3 != null) {
            return _BatteryAndroid3!!
        }
        _BatteryAndroid3 = ImageVector.Builder(
            name = "BatteryAndroid3",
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
                moveTo(380f, 660f)
                lineTo(750f, 660f)
                quadTo(762.75f, 660f, 771.38f, 651.37f)
                quadTo(780f, 642.75f, 780f, 630f)
                lineTo(780f, 330f)
                quadTo(780f, 317.25f, 771.38f, 308.62f)
                quadTo(762.75f, 300f, 750f, 300f)
                lineTo(380f, 300f)
                lineTo(380f, 660f)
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
            }
        }.build()
        return _BatteryAndroid3!!
    }

@Suppress("ObjectPropertyName")
private var _BatteryAndroid3: ImageVector? = null
