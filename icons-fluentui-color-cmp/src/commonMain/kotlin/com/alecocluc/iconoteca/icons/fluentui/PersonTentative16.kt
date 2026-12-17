package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.PersonTentative16: ImageVector
    get() {
        if (_PersonTentative16 != null) {
            return _PersonTentative16!!
        }
        _PersonTentative16 = ImageVector.Builder(
            name = "PersonTentative16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF7A41DC), start = Offset(4.38f, 8.8f), end = Offset(6.62f, 14.75f), tileMode = TileMode.Clamp),
            ) {
                moveTo(6.76f, 8f)
                horizontalLineTo(3.5f)
                curveTo(2.67f, 8f, 2f, 8.67f, 2f, 9.5f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 1.97f, 1.86f, 4f, 5f, 4f)
                curveToRelative(0.22f, 0f, 0.43f, -0.01f, 0.64f, -0.03f)
                arcTo(4.5f, 4.5f, 0f, false, true, 6.76f, 8f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0x00885EDB), 1f to Color(0xFFE362F8), start = Offset(7f, 7.29f), end = Offset(10.16f, 17.14f), tileMode = TileMode.Clamp),
            ) {
                moveTo(6.76f, 8f)
                horizontalLineTo(3.5f)
                curveTo(2.67f, 8f, 2f, 8.67f, 2f, 9.5f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 1.97f, 1.86f, 4f, 5f, 4f)
                curveToRelative(0.22f, 0f, 0.43f, -0.01f, 0.64f, -0.03f)
                arcTo(4.5f, 4.5f, 0f, false, true, 6.76f, 8f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.42f to Color(0xFF30116E), 1f to Color(0x0030116E), center = Offset(10.5f, 11f), radius = 6.5f, tileMode = TileMode.Clamp),
                fillAlpha = 0.5f,
            ) {
                moveTo(6.76f, 8f)
                horizontalLineTo(3.5f)
                curveTo(2.67f, 8f, 2f, 8.67f, 2f, 9.5f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 1.97f, 1.86f, 4f, 5f, 4f)
                curveToRelative(0.22f, 0f, 0.43f, -0.01f, 0.64f, -0.03f)
                arcTo(4.5f, 4.5f, 0f, false, true, 6.76f, 8f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF7A41DC), start = Offset(5.56f, 2.23f), end = Offset(8.36f, 6.71f), tileMode = TileMode.Clamp),
            ) {
                moveTo(7f, 1.5f)
                arcTo(2.75f, 2.75f, 0f, true, true, 7f, 7f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 0f, -5.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF29C3FF), 1f to Color(0xFF0078D4), start = Offset(6f, 6.28f), end = Offset(14.33f, 16.95f), tileMode = TileMode.Clamp),
            ) {
                moveTo(10.5f, 6f)
                horizontalLineToRelative(0.28f)
                lineToRelative(-4.77f, 4.78f)
                lineTo(6f, 10.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 10.5f, 6f)
                close()
                moveToRelative(-3.52f, 7.3f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -0.74f, -1.34f)
                lineToRelative(5.61f, -5.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.1f, -0.12f)
                curveToRelative(0.5f, 0.17f, 0.95f, 0.42f, 1.36f, 0.74f)
                lineToRelative(-6.33f, 6.33f)
                close()
                moveToRelative(7.78f, -4.26f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -0.74f, -1.35f)
                lineToRelative(-6.33f, 6.33f)
                curveToRelative(0.4f, 0.32f, 0.87f, 0.57f, 1.37f, 0.74f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.09f, -0.11f)
                lineToRelative(5.6f, -5.61f)
                close()
                moveToRelative(-4.54f, 5.95f)
                lineToRelative(0.28f, 0.01f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.78f)
                lineToRelative(-4.78f, 4.77f)
                close()
            }
        }.build()
        return _PersonTentative16!!
    }

@Suppress("ObjectPropertyName")
private var _PersonTentative16: ImageVector? = null
