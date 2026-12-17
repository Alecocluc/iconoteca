package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.BatteryShare: ImageVector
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
                moveTo(400f, 670f)
                lineTo(400f, 490f)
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
                moveTo(280f, 880f)
                lineTo(280f, 144f)
                lineTo(400f, 144f)
                lineTo(400f, 80f)
                lineTo(560f, 80f)
                lineTo(560f, 144f)
                lineTo(680f, 144f)
                lineTo(680f, 314f)
                lineTo(620f, 314f)
                lineTo(620f, 204f)
                lineTo(340f, 204f)
                lineTo(340f, 820f)
                lineTo(620f, 820f)
                lineTo(620f, 726f)
                lineTo(680f, 726f)
                lineTo(680f, 880f)
                lineTo(280f, 880f)
                close()
            }
        }.build()
        return _BatteryShare!!
    }

@Suppress("ObjectPropertyName")
private var _BatteryShare: ImageVector? = null
