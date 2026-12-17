package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.ArrowSync20: ImageVector
    get() {
        if (_ArrowSync20 != null) {
            return _ArrowSync20!!
        }
        _ArrowSync20 = ImageVector.Builder(
            name = "ArrowSync20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0f to Color(0xFF22918B), 1f to Color(0xFF20AC9D), start = Offset(14f, 16.5f), end = Offset(6f, 0f), tileMode = TileMode.Clamp),
            ) {
                moveTo(8.3f, 0.3f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, 0f)
                lineToRelative(2.5f, 2.5f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.4f)
                lineTo(9.7f, 6.7f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, -1.4f)
                lineToRelative(0.7f, -0.7f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -2.51f, 9.63f)
                arcToRelative(1f, 1f, 0f, false, true, -1.28f, 1.54f)
                arcTo(7.49f, 7.49f, 0f, false, true, 9.14f, 2.55f)
                lineToRelative(-0.85f, -0.84f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.42f)
                close()
                moveToRelative(5.11f, 4.08f)
                arcToRelative(1f, 1f, 0f, false, true, 1.41f, -0.12f)
                arcToRelative(7.49f, 7.49f, 0f, false, true, -3.96f, 13.2f)
                lineToRelative(0.85f, 0.83f)
                arcToRelative(1f, 1f, 0f, false, true, -1.42f, 1.42f)
                lineToRelative(-2.5f, -2.5f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.42f)
                lineToRelative(2.5f, -2.5f)
                arcToRelative(1f, 1f, 0f, false, true, 1.42f, 1.42f)
                lineToRelative(-0.7f, 0.7f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 2.53f, -9.62f)
                arcToRelative(1f, 1f, 0f, false, true, -0.13f, -1.41f)
                close()
            }
        }.build()
        return _ArrowSync20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowSync20: ImageVector? = null
