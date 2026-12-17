package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.BatteryShare: ImageVector
    get() {
        if (_BatteryShare != null) {
            return _BatteryShare!!
        }
        _BatteryShare = ImageVector.Builder(
            name = "BatteryShare",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(310f, 880f)
                quadTo(297.25f, 880f, 288.63f, 871.37f)
                quadTo(280f, 862.75f, 280f, 850f)
                lineTo(280f, 174f)
                quadTo(280f, 161.25f, 288.63f, 152.62f)
                quadTo(297.25f, 144f, 310f, 144f)
                lineTo(400f, 144f)
                lineTo(400f, 80f)
                lineTo(560f, 80f)
                lineTo(560f, 144f)
                lineTo(650f, 144f)
                quadTo(662.75f, 144f, 671.38f, 152.62f)
                quadTo(680f, 161.25f, 680f, 174f)
                lineTo(680f, 314f)
                lineTo(620f, 314f)
                lineTo(620f, 204f)
                lineTo(340f, 204f)
                lineTo(340f, 820f)
                lineTo(620f, 820f)
                lineTo(620f, 726f)
                lineTo(680f, 726f)
                lineTo(680f, 850f)
                quadTo(680f, 862.75f, 671.38f, 871.37f)
                quadTo(662.75f, 880f, 650f, 880f)
                lineTo(310f, 880f)
                close()
                moveTo(400f, 670f)
                lineTo(400f, 550f)
                quadTo(400f, 525f, 417.63f, 507.5f)
                quadTo(435.25f, 490f, 460f, 490f)
                lineTo(681f, 490f)
                lineTo(608f, 416f)
                lineTo(650f, 374f)
                lineTo(796f, 520f)
                lineTo(650f, 666f)
                lineTo(607f, 623f)
                lineTo(681f, 550f)
                lineTo(460f, 550f)
                lineTo(460f, 670f)
                lineTo(400f, 670f)
                close()
            }
        }.build()
        return _BatteryShare!!
    }

@Suppress("ObjectPropertyName")
private var _BatteryShare: ImageVector? = null
