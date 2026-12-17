package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.PhoneEnabled: ImageVector
    get() {
        if (_PhoneEnabled != null) {
            return _PhoneEnabled!!
        }
        _PhoneEnabled = ImageVector.Builder(
            name = "PhoneEnabled",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 840f)
                lineTo(120f, 840f)
                lineTo(120f, 625f)
                lineTo(301f, 586f)
                lineTo(418f, 707f)
                quadTo(465f, 681f, 506f, 649.5f)
                quadTo(547f, 618f, 583f, 582f)
                quadTo(615f, 550f, 644.5f, 511.5f)
                quadTo(674f, 473f, 702f, 428f)
                lineTo(585f, 309f)
                lineTo(625f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 180f)
                quadTo(840f, 289f, 783.5f, 406f)
                quadTo(727f, 523f, 624f, 625f)
                quadTo(522f, 727f, 405f, 783.5f)
                quadTo(288f, 840f, 180f, 840f)
                close()
                moveTo(731f, 372f)
                quadTo(757f, 312f, 768.5f, 265f)
                quadTo(780f, 218f, 780f, 180f)
                lineTo(673f, 180f)
                lineTo(650f, 290f)
                lineTo(731f, 372f)
                close()
                moveTo(362f, 735f)
                lineTo(283f, 652f)
                lineTo(180f, 673f)
                lineTo(180f, 780f)
                quadTo(225f, 778f, 273f, 766f)
                quadTo(321f, 754f, 362f, 735f)
                close()
                moveTo(731f, 372f)
                close()
                moveTo(362f, 735f)
                close()
            }
        }.build()
        return _PhoneEnabled!!
    }

@Suppress("ObjectPropertyName")
private var _PhoneEnabled: ImageVector? = null
