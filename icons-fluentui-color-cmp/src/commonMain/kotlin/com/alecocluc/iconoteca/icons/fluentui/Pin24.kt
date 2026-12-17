package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Pin24: ImageVector
    get() {
        if (_Pin24 != null) {
            return _Pin24!!
        }
        _Pin24 = ImageVector.Builder(
            name = "Pin24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0.45f to Color(0xFF7B7BFF), 1f to Color(0xFF102784), start = Offset(4.63f, 19.37f), end = Offset(9.5f, 15.65f), tileMode = TileMode.Clamp),
            ) {
                moveToRelative(9.53f, 15.53f)
                lineToRelative(-5.25f, 5.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, -1.06f)
                lineToRelative(5.25f, -5.25f)
                lineToRelative(1.06f, 1.06f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF43E5CA), 1f to Color(0xFF1384B1), start = Offset(4.61f, 5.48f), end = Offset(16.96f, 18.32f), tileMode = TileMode.Clamp),
            ) {
                moveToRelative(21.07f, 7.76f)
                lineToRelative(-4.83f, -4.83f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, -4.4f, 0.72f)
                lineTo(9.4f, 8.52f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.42f, 0.37f)
                lineTo(4.8f, 10.33f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -0.48f, 2.07f)
                lineToRelative(7.27f, 7.27f)
                curveToRelative(0.66f, 0.65f, 1.77f, 0.4f, 2.07f, -0.48f)
                lineToRelative(1.44f, -4.17f)
                curveToRelative(0.06f, -0.18f, 0.2f, -0.33f, 0.37f, -0.42f)
                lineToRelative(4.87f, -2.44f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, 0.72f, -4.4f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFFE362F8), 1f to Color(0x009966FF), center = Offset(17.795f, 16.4942f), radius = 7.9595f, tileMode = TileMode.Clamp),
                fillAlpha = 0.8f,
            ) {
                moveToRelative(21.07f, 7.76f)
                lineToRelative(-4.83f, -4.83f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, -4.4f, 0.72f)
                lineTo(9.4f, 8.52f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.42f, 0.37f)
                lineTo(4.8f, 10.33f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -0.48f, 2.07f)
                lineToRelative(7.27f, 7.27f)
                curveToRelative(0.66f, 0.65f, 1.77f, 0.4f, 2.07f, -0.48f)
                lineToRelative(1.44f, -4.17f)
                curveToRelative(0.06f, -0.18f, 0.2f, -0.33f, 0.37f, -0.42f)
                lineToRelative(4.87f, -2.44f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, 0.72f, -4.4f)
                close()
            }
        }.build()
        return _Pin24!!
    }

@Suppress("ObjectPropertyName")
private var _Pin24: ImageVector? = null
