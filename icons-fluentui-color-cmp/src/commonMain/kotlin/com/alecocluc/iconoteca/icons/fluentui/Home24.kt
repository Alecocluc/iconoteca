package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Home24: ImageVector
    get() {
        if (_Home24 != null) {
            return _Home24!!
        }
        _Home24 = ImageVector.Builder(
            name = "Home24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF944600), 1f to Color(0xFFCD8E02), start = Offset(12f, 13f), end = Offset(6.71f, 21.83f), tileMode = TileMode.Clamp),
            ) {
                moveTo(9f, 13f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(8f)
                horizontalLineTo(9f)
                verticalLineToRelative(-8f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFD394), 1f to Color(0xFFFFB357), start = Offset(4.72f, 3.17f), end = Offset(21.57f, 17.67f), tileMode = TileMode.Clamp),
            ) {
                moveTo(13.45f, 4.53f)
                curveToRelative(-0.84f, -0.7f, -2.06f, -0.7f, -2.9f, 0f)
                lineToRelative(-6.75f, 5.7f)
                curveToRelative(-0.5f, 0.43f, -0.8f, 1.05f, -0.8f, 1.72f)
                verticalLineToRelative(7.3f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineTo(9.5f)
                verticalLineToRelative(-5.75f)
                curveToRelative(0f, -0.68f, 0.54f, -1.23f, 1.22f, -1.25f)
                horizontalLineToRelative(2.56f)
                curveToRelative(0.68f, 0.02f, 1.22f, 0.57f, 1.22f, 1.25f)
                verticalLineTo(21f)
                horizontalLineToRelative(4.75f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineToRelative(-7.3f)
                curveToRelative(0f, -0.67f, -0.3f, -1.3f, -0.8f, -1.72f)
                lineToRelative(-6.75f, -5.7f)
                close()
            }
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0f to Color(0xFFFF921F), 1f to Color(0xFFEB4824), start = Offset(8.77f, -0.38f), end = Offset(13.16f, 11.51f), tileMode = TileMode.Clamp),
            ) {
                moveTo(12.8f, 2.3f)
                curveToRelative(-0.45f, -0.4f, -1.15f, -0.4f, -1.6f, 0f)
                lineTo(2.4f, 9.93f)
                curveToRelative(-0.5f, 0.43f, -0.54f, 1.18f, -0.1f, 1.67f)
                curveToRelative(0.45f, 0.5f, 1.22f, 0.54f, 1.72f, 0.1f)
                lineTo(12f, 4.77f)
                lineToRelative(7.98f, 6.93f)
                curveToRelative(0.5f, 0.44f, 1.27f, 0.4f, 1.71f, -0.1f)
                curveToRelative(0.45f, -0.49f, 0.4f, -1.24f, -0.1f, -1.67f)
                lineTo(12.8f, 2.3f)
                close()
            }
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0f to Color(0xFFFF921F), 1f to Color(0xFFEB4824), start = Offset(8.77f, -0.38f), end = Offset(13.16f, 11.51f), tileMode = TileMode.Clamp),
            ) {
                moveTo(11.2f, 2.3f)
                curveToRelative(0.45f, -0.4f, 1.15f, -0.4f, 1.6f, 0f)
                lineToRelative(8.8f, 7.63f)
                curveToRelative(0.5f, 0.43f, 0.54f, 1.18f, 0.1f, 1.67f)
                curveToRelative(-0.45f, 0.5f, -1.22f, 0.54f, -1.72f, 0.1f)
                lineTo(12f, 4.77f)
                lineTo(4.02f, 11.7f)
                curveToRelative(-0.5f, 0.44f, -1.27f, 0.4f, -1.71f, -0.1f)
                curveToRelative(-0.45f, -0.49f, -0.4f, -1.24f, 0.1f, -1.67f)
                lineTo(11.2f, 2.3f)
                close()
            }
        }.build()
        return _Home24!!
    }

@Suppress("ObjectPropertyName")
private var _Home24: ImageVector? = null
