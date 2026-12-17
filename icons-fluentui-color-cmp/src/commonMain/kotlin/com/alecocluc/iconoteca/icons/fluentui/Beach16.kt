package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Beach16: ImageVector
    get() {
        if (_Beach16 != null) {
            return _Beach16!!
        }
        _Beach16 = ImageVector.Builder(
            name = "Beach16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFCD3E1D), 1f to Color(0xFF592A00), start = Offset(7.68f, 8.26f), end = Offset(10.43f, 4.9f), tileMode = TileMode.Clamp),
            ) {
                moveToRelative(10.12f, 5.54f)
                lineToRelative(-0.87f, -0.49f)
                lineToRelative(-2.19f, 3.87f)
                lineToRelative(0.87f, 0.5f)
                lineToRelative(2.19f, -3.88f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFC7A3), 1f to Color(0xFFFFA43D), start = Offset(7.27f, 12.75f), end = Offset(7.27f, 8.73f), tileMode = TileMode.Clamp),
            ) {
                moveTo(3.88f, 12.5f)
                lineTo(6f, 13.56f)
                lineToRelative(1.71f, -1.2f)
                lineToRelative(1.79f, 1.2f)
                lineToRelative(2f, -0.7f)
                horizontalLineToRelative(0.8f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, -9f, 0.2f)
                lineToRelative(0.58f, -0.75f)
                verticalLineToRelative(0.2f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.06f to Color(0xFF0FAFFF), 1f to Color(0xFF0078D4), start = Offset(7.82f, 13.87f), end = Offset(7.82f, 11.75f), tileMode = TileMode.Clamp),
            ) {
                moveTo(4.12f, 11.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.5f, 0.34f)
                arcToRelative(1.42f, 1.42f, 0f, false, false, 2.72f, 0.06f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.94f, 0f)
                arcTo(1.42f, 1.42f, 0f, false, false, 11f, 12.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.95f, 0f)
                curveToRelative(0.24f, 0.74f, 0.95f, 1.2f, 1.67f, 1.2f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                arcToRelative(2.8f, 2.8f, 0f, false, true, -2.14f, -1.01f)
                arcToRelative(2.41f, 2.41f, 0f, false, true, -3.67f, 0.04f)
                arcToRelative(2.41f, 2.41f, 0f, false, true, -3.62f, 0.02f)
                curveToRelative(-0.17f, 0.24f, -0.39f, 0.43f, -0.63f, 0.58f)
                curveToRelative(-0.5f, 0.3f, -1.06f, 0.38f, -1.56f, 0.38f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                arcToRelative(2f, 2f, 0f, false, false, 1.04f, -0.23f)
                curveToRelative(0.26f, -0.16f, 0.49f, -0.43f, 0.61f, -0.94f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.47f, -0.38f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFAA1D2D), 1f to Color(0xFFFB6F7B), start = Offset(13.16f, 9.2f), end = Offset(6.97f, 1.16f), tileMode = TileMode.Clamp),
            ) {
                moveTo(12.66f, 7.8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.69f, -0.2f)
                lineToRelative(0.1f, -0.17f)
                arcTo(4.33f, 4.33f, 0f, false, false, 11.9f, 1.6f)
                arcToRelative(4.14f, 4.14f, 0f, false, false, -5.73f, 1.6f)
                lineToRelative(-0.1f, 0.19f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.18f, 0.68f)
                lineToRelative(6.4f, 3.73f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFECBE6), 1f to Color(0xFFFDAFD9), start = Offset(11.93f, 4.78f), end = Offset(8.54f, 3.68f), tileMode = TileMode.Clamp),
            ) {
                moveTo(12.01f, 1.65f)
                curveToRelative(0.22f, 1f, 0.06f, 3.27f, -1.03f, 5.15f)
                lineTo(8.25f, 5.22f)
                arcToRelative(7.93f, 7.93f, 0f, false, true, 3.76f, -3.57f)
                close()
            }
        }.build()
        return _Beach16!!
    }

@Suppress("ObjectPropertyName")
private var _Beach16: ImageVector? = null
