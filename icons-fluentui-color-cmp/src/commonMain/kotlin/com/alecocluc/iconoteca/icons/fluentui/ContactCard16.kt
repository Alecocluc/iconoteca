package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.ContactCard16: ImageVector
    get() {
        if (_ContactCard16 != null) {
            return _ContactCard16!!
        }
        _ContactCard16 = ImageVector.Builder(
            name = "ContactCard16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFB3E0FF), 1f to Color(0xFF8CD0FF), start = Offset(6f, 3f), end = Offset(8.94f, 13.16f), tileMode = TileMode.Clamp),
            ) {
                moveTo(1f, 4.75f)
                curveTo(1f, 3.78f, 1.78f, 3f, 2.75f, 3f)
                horizontalLineToRelative(10.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(6.5f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineTo(2.75f)
                curveTo(1.78f, 13f, 1f, 12.22f, 1f, 11.25f)
                verticalLineToRelative(-6.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.45f to Color(0x00FF6CE8), 1f to Color(0xFFFF6CE8), start = Offset(10.17f, 4.23f), end = Offset(12.63f, 18.6f), tileMode = TileMode.Clamp),
                fillAlpha = 0.7f,
            ) {
                moveTo(1f, 4.75f)
                curveTo(1f, 3.78f, 1.78f, 3f, 2.75f, 3f)
                horizontalLineToRelative(10.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(6.5f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineTo(2.75f)
                curveTo(1.78f, 13f, 1f, 12.22f, 1f, 11.25f)
                verticalLineToRelative(-6.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0078D4), 1f to Color(0xFF0067BF), start = Offset(10.64f, 5.54f), end = Offset(12.65f, 13.2f), tileMode = TileMode.Clamp),
            ) {
                moveTo(9.5f, 6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-3f)
                close()
                moveToRelative(0f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-3f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF7A41DC), start = Offset(3f, 6.81f), end = Offset(4f, 11.38f), tileMode = TileMode.Clamp),
            ) {
                moveTo(3.86f, 8.4f)
                arcToRelative(0.86f, 0.86f, 0f, false, false, -0.86f, 0.85f)
                curveToRelative(0f, 0.77f, 0.52f, 1.43f, 1.27f, 1.62f)
                lineToRelative(0.05f, 0.01f)
                curveToRelative(0.62f, 0.16f, 1.27f, 0.16f, 1.88f, 0f)
                horizontalLineToRelative(0.06f)
                arcToRelative(1.67f, 1.67f, 0f, false, false, 1.26f, -1.63f)
                arcToRelative(0.86f, 0.86f, 0f, false, false, -0.86f, -0.86f)
                horizontalLineToRelative(-2.8f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF7A41DC), start = Offset(3.9f, 4.1f), end = Offset(5.93f, 7.57f), tileMode = TileMode.Clamp),
            ) {
                moveTo(5.26f, 7.71f)
                arcToRelative(1.36f, 1.36f, 0f, true, false, 0f, -2.71f)
                arcToRelative(1.36f, 1.36f, 0f, false, false, 0f, 2.71f)
                close()
            }
        }.build()
        return _ContactCard16!!
    }

@Suppress("ObjectPropertyName")
private var _ContactCard16: ImageVector? = null
