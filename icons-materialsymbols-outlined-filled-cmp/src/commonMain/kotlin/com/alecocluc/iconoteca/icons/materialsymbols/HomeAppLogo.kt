package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.HomeAppLogo: ImageVector
    get() {
        if (_HomeAppLogo != null) {
            return _HomeAppLogo!!
        }
        _HomeAppLogo = ImageVector.Builder(
            name = "HomeAppLogo",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(233f, 840f)
                quadTo(186f, 840f, 153f, 807f)
                quadTo(120f, 774f, 120f, 727f)
                lineTo(120f, 480f)
                quadTo(120f, 457f, 128.5f, 436.5f)
                quadTo(137f, 416f, 153f, 400f)
                lineTo(401f, 153f)
                quadTo(418f, 136f, 438.5f, 128f)
                quadTo(459f, 120f, 480f, 120f)
                quadTo(502f, 120f, 522.5f, 128f)
                quadTo(543f, 136f, 560f, 153f)
                lineTo(598f, 191f)
                lineTo(285f, 505f)
                lineTo(285f, 675f)
                lineTo(675f, 675f)
                lineTo(675f, 505f)
                lineTo(523f, 352f)
                lineTo(641f, 234f)
                lineTo(807f, 400f)
                quadTo(823f, 416f, 831.5f, 436.5f)
                quadTo(840f, 457f, 840f, 480f)
                lineTo(840f, 727f)
                quadTo(840f, 774f, 807.5f, 807f)
                quadTo(775f, 840f, 728f, 840f)
                lineTo(233f, 840f)
                close()
            }
        }.build()
        return _HomeAppLogo!!
    }

@Suppress("ObjectPropertyName")
private var _HomeAppLogo: ImageVector? = null
