package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.HeartBreak: ImageVector
    get() {
        if (_HeartBreak != null) {
            return _HeartBreak!!
        }
        _HeartBreak = ImageVector.Builder(
            name = "HeartBreak",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(239.81f, 99.5f)
                curveToRelative(-5.19f, 67.42f, -103.7f, 121.23f, -108f, 123.54f)
                arcToRelative(8f, 8f, 0f, false, true, -7.58f, 0f)
                curveTo(119.8f, 220.67f, 16f, 164f, 16f, 94f)
                arcToRelative(62f, 62f, 0f, false, true, 96.47f, -51.55f)
                arcToRelative(4f, 4f, 0f, false, true, 0.61f, 6.17f)
                lineTo(99.72f, 62f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 11.31f)
                lineToRelative(32.53f, 32.53f)
                lineTo(111f, 127f)
                arcToRelative(8f, 8f, 0f, true, false, 11.31f, 11.31f)
                lineToRelative(26.88f, -26.87f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -11.31f)
                lineTo(116.7f, 67.63f)
                lineToRelative(17.47f, -17.47f)
                horizontalLineToRelative(0f)
                arcTo(61.63f, 61.63f, 0f, false, true, 178.41f, 32f)
                curveTo(214.73f, 32.23f, 242.59f, 63.29f, 239.81f, 99.5f)
                close()
            }
        }.build()
        return _HeartBreak!!
    }

@Suppress("ObjectPropertyName")
private var _HeartBreak: ImageVector? = null
