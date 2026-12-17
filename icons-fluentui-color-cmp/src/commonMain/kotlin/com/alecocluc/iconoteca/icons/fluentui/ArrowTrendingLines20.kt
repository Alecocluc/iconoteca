package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.ArrowTrendingLines20: ImageVector
    get() {
        if (_ArrowTrendingLines20 != null) {
            return _ArrowTrendingLines20!!
        }
        _ArrowTrendingLines20 = ImageVector.Builder(
            name = "ArrowTrendingLines20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0094F0), 1f to Color(0xFF2764E7), start = Offset(17.91f, 8.48f), end = Offset(2.09f, 18f), tileMode = TileMode.Clamp),
            ) {
                moveTo(17f, 10f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(7f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineToRelative(-7f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0094F0), 1f to Color(0xFF2764E7), start = Offset(17.91f, 8.48f), end = Offset(2.09f, 18f), tileMode = TileMode.Clamp),
            ) {
                moveTo(9f, 12f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineToRelative(-5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0094F0), 1f to Color(0xFF2764E7), start = Offset(17.91f, 8.48f), end = Offset(2.09f, 18f), tileMode = TileMode.Clamp),
            ) {
                moveTo(5f, 15f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineToRelative(-2f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0094F0), 1f to Color(0xFF2764E7), start = Offset(17.91f, 8.48f), end = Offset(2.09f, 18f), tileMode = TileMode.Clamp),
            ) {
                moveTo(12f, 13f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineToRelative(-3f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
            }
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0f to Color(0xFF22918B), 1f to Color(0xFF20AC9D), start = Offset(3.05f, 11.5f), end = Offset(18f, 1.22f), tileMode = TileMode.Clamp),
            ) {
                moveTo(14f, 4f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineToRelative(-0.59f)
                lineToRelative(-3.8f, 3.8f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, 0f)
                lineTo(8.5f, 6.9f)
                lineToRelative(-4.3f, 4.3f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, -1.42f)
                lineToRelative(5f, -5f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, 0f)
                lineToRelative(2.3f, 2.3f)
                lineTo(14.59f, 4f)
                horizontalLineTo(14f)
                close()
            }
        }.build()
        return _ArrowTrendingLines20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowTrendingLines20: ImageVector? = null
