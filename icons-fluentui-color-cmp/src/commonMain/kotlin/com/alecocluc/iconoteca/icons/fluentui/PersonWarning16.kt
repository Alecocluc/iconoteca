package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.PersonWarning16: ImageVector
    get() {
        if (_PersonWarning16 != null) {
            return _PersonWarning16!!
        }
        _PersonWarning16 = ImageVector.Builder(
            name = "PersonWarning16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF7A41DC), start = Offset(4.38f, 8.8f), end = Offset(6.62f, 14.75f), tileMode = TileMode.Clamp),
            ) {
                moveTo(10.5f, 8f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 1.97f, -1.86f, 4f, -5f, 4f)
                curveToRelative(-3.14f, 0f, -5f, -2.03f, -5f, -4f)
                verticalLineToRelative(-0.5f)
                curveTo(2f, 8.67f, 2.67f, 8f, 3.5f, 8f)
                horizontalLineToRelative(7f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0x00885EDB), 1f to Color(0xFFE362F8), start = Offset(7f, 7.29f), end = Offset(10.16f, 17.14f), tileMode = TileMode.Clamp),
            ) {
                moveTo(10.5f, 8f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 1.97f, -1.86f, 4f, -5f, 4f)
                curveToRelative(-3.14f, 0f, -5f, -2.03f, -5f, -4f)
                verticalLineToRelative(-0.5f)
                curveTo(2f, 8.67f, 2.67f, 8f, 3.5f, 8f)
                horizontalLineToRelative(7f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xBF0A1852), 1f to Color(0x000A1852), center = Offset(9.8502f, 14.8677f), radius = 9.0351f, tileMode = TileMode.Clamp),
                fillAlpha = 0.75f,
            ) {
                moveTo(10.5f, 8f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 1.97f, -1.86f, 4f, -5f, 4f)
                curveToRelative(-3.14f, 0f, -5f, -2.03f, -5f, -4f)
                verticalLineToRelative(-0.5f)
                curveTo(2f, 8.67f, 2.67f, 8f, 3.5f, 8f)
                horizontalLineToRelative(7f)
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
                fill = Brush.linearGradient(0f to Color(0xFFFFCD0F), 1f to Color(0xFFFE8401), start = Offset(8.41f, 5.59f), end = Offset(14.31f, 16.84f), tileMode = TileMode.Clamp),
            ) {
                moveToRelative(10.6f, 7.55f)
                lineToRelative(-3.5f, 7f)
                arcTo(1f, 1f, 0f, false, false, 8f, 16f)
                horizontalLineToRelative(7f)
                arcToRelative(1f, 1f, 0f, false, false, 0.9f, -1.45f)
                lineToRelative(-3.5f, -7f)
                arcToRelative(1f, 1f, 0f, false, false, -1.8f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF4A4A4A), 1f to Color(0xFF212121), start = Offset(10.16f, 8.99f), end = Offset(13.37f, 14.7f), tileMode = TileMode.Clamp),
            ) {
                moveTo(12f, 9.5f)
                verticalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                verticalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 1f, 0f)
                close()
                moveToRelative(-0.5f, 5.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                close()
            }
        }.build()
        return _PersonWarning16!!
    }

@Suppress("ObjectPropertyName")
private var _PersonWarning16: ImageVector? = null
