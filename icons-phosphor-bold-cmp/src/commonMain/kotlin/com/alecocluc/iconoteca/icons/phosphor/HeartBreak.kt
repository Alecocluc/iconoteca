package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.HeartBreak: ImageVector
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
                moveTo(178f, 28f)
                arcToRelative(65.6f, 65.6f, 0f, false, false, -46.67f, 19.33f)
                lineTo(128f, 50.66f)
                lineToRelative(-3.33f, -3.33f)
                arcTo(66f, 66f, 0f, false, false, 12f, 94f)
                curveToRelative(0f, 72.34f, 105.81f, 130.14f, 110.31f, 132.57f)
                arcToRelative(12f, 12f, 0f, false, false, 11.38f, 0f)
                curveTo(138.19f, 224.14f, 244f, 166.34f, 244f, 94f)
                arcTo(66.08f, 66.08f, 0f, false, false, 178f, 28f)
                close()
                moveToRelative(-5.49f, 142.36f)
                arcTo(328.69f, 328.69f, 0f, false, true, 128f, 202.16f)
                arcToRelative(328.69f, 328.69f, 0f, false, true, -44.51f, -31.8f)
                curveTo(61.82f, 151.77f, 36f, 123.42f, 36f, 94f)
                arcToRelative(42f, 42f, 0f, false, true, 71.7f, -29.7f)
                lineTo(111f, 67.63f)
                lineToRelative(-7.52f, 7.52f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 17f)
                lineToRelative(21.7f, 21.7f)
                lineToRelative(-13.7f, 13.69f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, 17f)
                lineToRelative(22.18f, -22.19f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -17f)
                lineTo(129f, 83.63f)
                lineTo(148.3f, 64.3f)
                arcTo(42f, 42f, 0f, false, true, 220f, 94f)
                curveTo(220f, 123.42f, 194.18f, 151.77f, 172.51f, 170.36f)
                close()
            }
        }.build()
        return _HeartBreak!!
    }

@Suppress("ObjectPropertyName")
private var _HeartBreak: ImageVector? = null
