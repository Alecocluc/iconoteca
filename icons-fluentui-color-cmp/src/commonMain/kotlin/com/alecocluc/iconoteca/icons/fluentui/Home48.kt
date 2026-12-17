package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Home48: ImageVector
    get() {
        if (_Home48 != null) {
            return _Home48!!
        }
        _Home48 = ImageVector.Builder(
            name = "Home48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF944600), 1f to Color(0xFFCD8E02), start = Offset(24.07f, 27f), end = Offset(13.48f, 44.65f), tileMode = TileMode.Clamp),
            ) {
                moveTo(18.07f, 27f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(16f)
                horizontalLineToRelative(-12f)
                verticalLineTo(27f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFD394), 1f to Color(0xFFFFB357), start = Offset(10.31f, 5.24f), end = Offset(45.17f, 32f), tileMode = TileMode.Clamp),
            ) {
                moveTo(26.46f, 7.86f)
                arcToRelative(3.78f, 3.78f, 0f, false, false, -4.79f, 0f)
                lineTo(8.5f, 18.6f)
                arcToRelative(3.91f, 3.91f, 0f, false, false, -1.43f, 3.03f)
                verticalLineTo(39.1f)
                arcTo(3.86f, 3.86f, 0f, false, false, 10.89f, 43f)
                horizontalLineToRelative(8.18f)
                verticalLineTo(30.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.5f, -2.5f)
                horizontalLineToRelative(5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.5f, 2.5f)
                verticalLineTo(43f)
                horizontalLineToRelative(8.17f)
                arcToRelative(3.86f, 3.86f, 0f, false, false, 3.83f, -3.89f)
                verticalLineTo(21.63f)
                curveToRelative(0f, -1.18f, -0.53f, -2.3f, -1.43f, -3.03f)
                lineTo(26.46f, 7.86f)
                close()
            }
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0f to Color(0xFFFF921F), 1f to Color(0xFFEB4824), start = Offset(17.82f, 0.72f), end = Offset(25.31f, 22.45f), tileMode = TileMode.Clamp),
            ) {
                moveToRelative(24.07f, 9.33f)
                lineToRelative(-16f, 13.21f)
                curveToRelative(-0.86f, 0.7f, -2.14f, 0.59f, -2.85f, -0.26f)
                curveToRelative(-0.72f, -0.84f, -0.6f, -2.1f, 0.26f, -2.8f)
                lineToRelative(16.8f, -13.85f)
                arcToRelative(2.83f, 2.83f, 0f, false, true, 3.52f, -0.03f)
                lineToRelative(16.8f, 13.6f)
                curveToRelative(0.88f, 0.68f, 1.02f, 1.93f, 0.32f, 2.78f)
                curveToRelative(-0.7f, 0.85f, -1.98f, 0.99f, -2.85f, 0.3f)
                lineToRelative(-16f, -12.95f)
                close()
            }
        }.build()
        return _Home48!!
    }

@Suppress("ObjectPropertyName")
private var _Home48: ImageVector? = null
