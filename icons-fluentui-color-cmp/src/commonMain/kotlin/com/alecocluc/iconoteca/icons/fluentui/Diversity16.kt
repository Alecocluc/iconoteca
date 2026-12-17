package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Diversity16: ImageVector
    get() {
        if (_Diversity16 != null) {
            return _Diversity16!!
        }
        _Diversity16 = ImageVector.Builder(
            name = "Diversity16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF52D17C), 1f to Color(0xFF22918B), start = Offset(5.52f, 5.95f), end = Offset(13.62f, 14.34f), tileMode = TileMode.Clamp),
            ) {
                moveTo(12.5f, 8.83f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 0f)
                lineToRelative(-2f, 1.15f)
                arcToRelative(1f, 1f, 0f, false, false, -0.5f, 0.87f)
                verticalLineToRelative(2.3f)
                curveToRelative(0f, 0.35f, 0.2f, 0.68f, 0.5f, 0.86f)
                lineToRelative(2f, 1.15f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 0f)
                lineTo(14.48f, 14f)
                arcToRelative(1f, 1f, 0f, false, false, 0.5f, -0.87f)
                verticalLineToRelative(-2.3f)
                arcToRelative(1f, 1f, 0f, false, false, -0.5f, -0.86f)
                lineTo(12.5f, 8.83f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 1f to Color(0xFF2764E7), start = Offset(1f, 9f), end = Offset(7f, 15f), tileMode = TileMode.Clamp),
            ) {
                moveTo(4f, 9f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, 6f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, -6f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFCD0F), 1f to Color(0xFFFE8401), start = Offset(6.5f, -2f), end = Offset(13.88f, 7.56f), tileMode = TileMode.Clamp),
            ) {
                moveTo(10.5f, 1f)
                curveTo(9.67f, 1f, 9f, 1.67f, 9f, 2.5f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(3f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-3f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFF24A9D), 1f to Color(0xFFD7257D), start = Offset(1.21f, 2.13f), end = Offset(5.36f, 6.43f), tileMode = TileMode.Clamp),
            ) {
                moveTo(2.91f, 1.67f)
                curveToRelative(0.45f, -0.9f, 1.73f, -0.9f, 2.18f, 0f)
                lineToRelative(1.78f, 3.54f)
                curveToRelative(0.4f, 0.82f, -0.18f, 1.79f, -1.1f, 1.79f)
                horizontalLineTo(2.23f)
                curveToRelative(-0.9f, 0f, -1.5f, -0.97f, -1.09f, -1.79f)
                lineToRelative(1.78f, -3.54f)
                close()
            }
        }.build()
        return _Diversity16!!
    }

@Suppress("ObjectPropertyName")
private var _Diversity16: ImageVector? = null
