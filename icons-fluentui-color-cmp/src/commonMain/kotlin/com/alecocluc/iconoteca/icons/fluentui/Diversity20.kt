package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Diversity20: ImageVector
    get() {
        if (_Diversity20 != null) {
            return _Diversity20!!
        }
        _Diversity20 = ImageVector.Builder(
            name = "Diversity20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF52D17C), 1f to Color(0xFF22918B), start = Offset(7.52f, 7.95f), end = Offset(15.62f, 16.34f), tileMode = TileMode.Clamp),
            ) {
                moveTo(14.5f, 10.83f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 0f)
                lineToRelative(-2f, 1.15f)
                arcToRelative(1f, 1f, 0f, false, false, -0.5f, 0.87f)
                verticalLineToRelative(2.3f)
                curveToRelative(0f, 0.35f, 0.2f, 0.68f, 0.5f, 0.86f)
                lineToRelative(2f, 1.15f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 0f)
                lineTo(16.48f, 16f)
                arcToRelative(1f, 1f, 0f, false, false, 0.5f, -0.87f)
                verticalLineToRelative(-2.3f)
                arcToRelative(1f, 1f, 0f, false, false, -0.5f, -0.86f)
                lineToRelative(-1.98f, -1.15f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 1f to Color(0xFF2764E7), start = Offset(3f, 11f), end = Offset(9f, 17f), tileMode = TileMode.Clamp),
            ) {
                moveTo(6f, 11f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, 6f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, -6f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFCD0F), 1f to Color(0xFFFE8401), start = Offset(8.5f, 0f), end = Offset(15.88f, 9.56f), tileMode = TileMode.Clamp),
            ) {
                moveTo(12.5f, 3f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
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
                fill = Brush.linearGradient(0f to Color(0xFFF24A9D), 1f to Color(0xFFD7257D), start = Offset(3.21f, 4.13f), end = Offset(7.36f, 8.43f), tileMode = TileMode.Clamp),
            ) {
                moveTo(4.91f, 3.67f)
                curveToRelative(0.45f, -0.9f, 1.73f, -0.9f, 2.18f, 0f)
                lineToRelative(1.78f, 3.54f)
                curveToRelative(0.4f, 0.82f, -0.18f, 1.79f, -1.1f, 1.79f)
                horizontalLineTo(4.23f)
                curveToRelative(-0.9f, 0f, -1.5f, -0.97f, -1.09f, -1.79f)
                lineToRelative(1.78f, -3.54f)
                close()
            }
        }.build()
        return _Diversity20!!
    }

@Suppress("ObjectPropertyName")
private var _Diversity20: ImageVector? = null
