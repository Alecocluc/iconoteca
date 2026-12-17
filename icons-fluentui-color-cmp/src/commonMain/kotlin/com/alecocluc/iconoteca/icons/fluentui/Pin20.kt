package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Pin20: ImageVector
    get() {
        if (_Pin20 != null) {
            return _Pin20!!
        }
        _Pin20 = ImageVector.Builder(
            name = "Pin20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0.11f to Color(0xFF7B7BFF), 0.56f to Color(0xFF102784), start = Offset(4.31f, 15.69f), end = Offset(11.1f, 10.28f), tileMode = TileMode.Clamp),
            ) {
                moveTo(8.03f, 11.97f)
                curveToRelative(0.3f, 0.3f, 0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(-3.75f, 3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, -1.06f)
                lineToRelative(3.75f, -3.75f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF43E5CA), 1f to Color(0xFF1384B1), start = Offset(3.91f, 4.77f), end = Offset(13.97f, 15.22f), tileMode = TileMode.Clamp),
            ) {
                moveTo(13.33f, 2.62f)
                arcToRelative(2f, 2f, 0f, false, false, -3.2f, 0.52f)
                lineTo(8.38f, 6.6f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.78f, 0.72f)
                lineTo(4f, 8.75f)
                arcToRelative(1f, 1f, 0f, false, false, -0.33f, 1.64f)
                lineToRelative(5.93f, 5.93f)
                arcToRelative(1f, 1f, 0f, false, false, 1.64f, -0.34f)
                lineToRelative(1.43f, -3.59f)
                curveToRelative(0.14f, -0.34f, 0.4f, -0.62f, 0.72f, -0.78f)
                lineToRelative(3.46f, -1.73f)
                arcToRelative(2f, 2f, 0f, false, false, 0.52f, -3.2f)
                lineToRelative(-4.05f, -4.06f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFFE362F8), 1f to Color(0x009966FF), center = Offset(14.6485f, 13.7316f), radius = 6.4805f, tileMode = TileMode.Clamp),
                fillAlpha = 0.8f,
            ) {
                moveTo(13.33f, 2.62f)
                arcToRelative(2f, 2f, 0f, false, false, -3.2f, 0.52f)
                lineTo(8.38f, 6.6f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.78f, 0.72f)
                lineTo(4f, 8.75f)
                arcToRelative(1f, 1f, 0f, false, false, -0.33f, 1.64f)
                lineToRelative(5.93f, 5.93f)
                arcToRelative(1f, 1f, 0f, false, false, 1.64f, -0.34f)
                lineToRelative(1.43f, -3.59f)
                curveToRelative(0.14f, -0.34f, 0.4f, -0.62f, 0.72f, -0.78f)
                lineToRelative(3.46f, -1.73f)
                arcToRelative(2f, 2f, 0f, false, false, 0.52f, -3.2f)
                lineToRelative(-4.05f, -4.06f)
                close()
            }
        }.build()
        return _Pin20!!
    }

@Suppress("ObjectPropertyName")
private var _Pin20: ImageVector? = null
