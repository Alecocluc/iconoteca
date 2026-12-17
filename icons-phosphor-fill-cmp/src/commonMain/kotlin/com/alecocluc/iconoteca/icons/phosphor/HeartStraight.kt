package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.HeartStraight: ImageVector
    get() {
        if (_HeartStraight != null) {
            return _HeartStraight!!
        }
        _HeartStraight = ImageVector.Builder(
            name = "HeartStraight",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 98f)
                arcToRelative(57.63f, 57.63f, 0f, false, true, -17f, 41f)
                lineTo(133.7f, 229.62f)
                arcToRelative(8f, 8f, 0f, false, true, -11.4f, 0f)
                lineTo(33f, 139f)
                arcToRelative(58f, 58f, 0f, false, true, 82f, -82.1f)
                lineTo(128f, 69.05f)
                lineToRelative(13.09f, -12.19f)
                arcTo(58f, 58f, 0f, false, true, 240f, 98f)
                close()
            }
        }.build()
        return _HeartStraight!!
    }

@Suppress("ObjectPropertyName")
private var _HeartStraight: ImageVector? = null
