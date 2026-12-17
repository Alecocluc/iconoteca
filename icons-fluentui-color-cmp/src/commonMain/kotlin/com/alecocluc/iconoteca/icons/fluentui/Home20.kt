package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Home20: ImageVector
    get() {
        if (_Home20 != null) {
            return _Home20!!
        }
        _Home20 = ImageVector.Builder(
            name = "Home20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF944600), 1f to Color(0xFFCD8E02), start = Offset(10f, 11f), end = Offset(6.63f, 18.49f), tileMode = TileMode.Clamp),
            ) {
                moveTo(7f, 11f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(6f)
                horizontalLineTo(7f)
                verticalLineToRelative(-6f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFD394), 1f to Color(0xFFFFB357), start = Offset(4.34f, 2.32f), end = Offset(18.07f, 13.48f), tileMode = TileMode.Clamp),
            ) {
                moveTo(11f, 3.38f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2f, 0f)
                lineTo(3.5f, 8.33f)
                curveToRelative(-0.32f, 0.28f, -0.5f, 0.69f, -0.5f, 1.11f)
                verticalLineToRelative(6.06f)
                curveToRelative(0f, 0.82f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(8f)
                verticalLineToRelative(-5.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(3f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(17f)
                horizontalLineToRelative(3.5f)
                curveToRelative(0.83f, 0f, 1.5f, -0.68f, 1.5f, -1.5f)
                verticalLineTo(9.44f)
                curveToRelative(0f, -0.42f, -0.18f, -0.83f, -0.5f, -1.11f)
                lineTo(11f, 3.38f)
                close()
            }
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0f to Color(0xFFFF921F), 1f to Color(0xFFEB4824), start = Offset(7.41f, 0.1f), end = Offset(10.93f, 9.6f), tileMode = TileMode.Clamp),
            ) {
                moveTo(10.64f, 2.24f)
                arcToRelative(0.99f, 0.99f, 0f, false, false, -1.28f, 0f)
                lineToRelative(-7.03f, 6.1f)
                arcToRelative(0.93f, 0.93f, 0f, false, false, -0.09f, 1.34f)
                curveToRelative(0.36f, 0.4f, 0.97f, 0.43f, 1.37f, 0.08f)
                lineTo(10f, 4.22f)
                lineToRelative(6.39f, 5.54f)
                arcToRelative(0.98f, 0.98f, 0f, false, false, 1.37f, -0.08f)
                curveToRelative(0.35f, -0.4f, 0.31f, -0.99f, -0.09f, -1.34f)
                lineToRelative(-7.03f, -6.1f)
                close()
            }
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0f to Color(0xFFFF921F), 1f to Color(0xFFEB4824), start = Offset(7.41f, 0.1f), end = Offset(10.93f, 9.6f), tileMode = TileMode.Clamp),
            ) {
                moveTo(9.36f, 2.24f)
                arcToRelative(0.99f, 0.99f, 0f, false, true, 1.28f, 0f)
                lineToRelative(7.03f, 6.1f)
                curveToRelative(0.4f, 0.35f, 0.44f, 0.95f, 0.09f, 1.34f)
                arcToRelative(0.98f, 0.98f, 0f, false, true, -1.37f, 0.08f)
                lineTo(10f, 4.22f)
                lineTo(3.61f, 9.76f)
                arcToRelative(0.98f, 0.98f, 0f, false, true, -1.37f, -0.08f)
                arcToRelative(0.93f, 0.93f, 0f, false, true, 0.09f, -1.34f)
                lineToRelative(7.03f, -6.1f)
                close()
            }
        }.build()
        return _Home20!!
    }

@Suppress("ObjectPropertyName")
private var _Home20: ImageVector? = null
