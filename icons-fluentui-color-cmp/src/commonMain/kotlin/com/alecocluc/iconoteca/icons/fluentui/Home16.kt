package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Home16: ImageVector
    get() {
        if (_Home16 != null) {
            return _Home16!!
        }
        _Home16 = ImageVector.Builder(
            name = "Home16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF944600), 1f to Color(0xFFCD8E02), start = Offset(8f, 9f), end = Offset(4.8f, 14.7f), tileMode = TileMode.Clamp),
            ) {
                moveTo(6f, 9f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(5f)
                horizontalLineTo(6f)
                verticalLineTo(9f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFD394), 1f to Color(0xFFFFB357), start = Offset(3.15f, 1.41f), end = Offset(14.93f, 10.98f), tileMode = TileMode.Clamp),
            ) {
                moveTo(8.69f, 2.27f)
                arcToRelative(1f, 1f, 0f, false, false, -1.38f, 0f)
                lineTo(2.47f, 6.85f)
                curveToRelative(-0.3f, 0.29f, -0.47f, 0.68f, -0.47f, 1.1f)
                verticalLineToRelative(4.56f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(-4f)
                curveToRelative(0f, -0.27f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(2f)
                curveToRelative(0.28f, 0f, 0.5f, 0.23f, 0.5f, 0.5f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(3f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(7.94f)
                curveToRelative(0f, -0.41f, -0.17f, -0.8f, -0.47f, -1.09f)
                lineTo(8.7f, 2.27f)
                close()
            }
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0f to Color(0xFFFF921F), 1f to Color(0xFFEB4824), start = Offset(10.26f, -0.7f), end = Offset(6.94f, 7.9f), tileMode = TileMode.Clamp),
            ) {
                moveToRelative(8f, 2.64f)
                lineToRelative(5.74f, 5.4f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.02f, -1.09f)
                lineToRelative(-5.9f, -5.57f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.72f, 0f)
                lineToRelative(-5.9f, 5.68f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.03f, 1.08f)
                lineTo(8f, 2.64f)
                close()
            }
        }.build()
        return _Home16!!
    }

@Suppress("ObjectPropertyName")
private var _Home16: ImageVector? = null
