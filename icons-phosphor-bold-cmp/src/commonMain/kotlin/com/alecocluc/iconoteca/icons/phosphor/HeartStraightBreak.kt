package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.HeartStraightBreak: ImageVector
    get() {
        if (_HeartStraightBreak != null) {
            return _HeartStraightBreak!!
        }
        _HeartStraightBreak = ImageVector.Builder(
            name = "HeartStraightBreak",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(225.84f, 54.16f)
                arcToRelative(62f, 62f, 0f, false, false, -87.6f, -0.08f)
                lineTo(128f, 63.94f)
                lineToRelative(-10.24f, -9.86f)
                arcToRelative(62f, 62f, 0f, false, false, -87.66f, 87.7f)
                lineToRelative(89.35f, 90.64f)
                arcToRelative(12f, 12f, 0f, false, false, 17.1f, 0f)
                lineToRelative(89.29f, -90.58f)
                arcToRelative(62f, 62f, 0f, false, false, 0f, -87.68f)
                close()
                moveToRelative(-17f, 70.77f)
                lineToRelative(-80.81f, 82f)
                lineToRelative(-80.87f, -82f)
                arcToRelative(38f, 38f, 0f, true, true, 53.74f, -53.74f)
                lineToRelative(0.16f, 0.16f)
                lineToRelative(9.67f, 9.31f)
                lineToRelative(-7f, 6.76f)
                arcToRelative(12f, 12f, 0f, false, false, -0.17f, 17.13f)
                lineTo(127f, 128f)
                lineToRelative(-7.52f, 7.51f)
                arcToRelative(12f, 12f, 0f, true, false, 17f, 17f)
                lineToRelative(16f, -16f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -17f)
                lineTo(129.13f, 96.16f)
                lineTo(155f, 71.29f)
                lineToRelative(0.16f, -0.16f)
                arcToRelative(38f, 38f, 0f, true, true, 53.68f, 53.8f)
                close()
            }
        }.build()
        return _HeartStraightBreak!!
    }

@Suppress("ObjectPropertyName")
private var _HeartStraightBreak: ImageVector? = null
