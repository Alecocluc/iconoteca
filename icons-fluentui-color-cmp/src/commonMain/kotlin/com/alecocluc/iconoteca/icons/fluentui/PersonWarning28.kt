package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.PersonWarning28: ImageVector
    get() {
        if (_PersonWarning28 != null) {
            return _PersonWarning28!!
        }
        _PersonWarning28 = ImageVector.Builder(
            name = "PersonWarning28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF7A41DC), start = Offset(8.76f, 17.33f), end = Offset(11.99f, 27.65f), tileMode = TileMode.Clamp),
            ) {
                moveTo(21.13f, 16f)
                horizontalLineTo(7f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(0.71f)
                curveTo(4f, 23.43f, 8.21f, 26f, 14f, 26f)
                curveToRelative(5.16f, 0f, 9.06f, -2.15f, 9.85f, -5.15f)
                lineTo(21.13f, 16f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0x00885EDB), 1f to Color(0xFFE362F8), start = Offset(14f, 14.81f), end = Offset(18.52f, 31.71f), tileMode = TileMode.Clamp),
            ) {
                moveTo(21.13f, 16f)
                horizontalLineTo(7f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(0.71f)
                curveTo(4f, 23.43f, 8.21f, 26f, 14f, 26f)
                curveToRelative(5.16f, 0f, 9.06f, -2.15f, 9.85f, -5.15f)
                lineTo(21.13f, 16f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xBF0A1852), 1f to Color(0x000A1852), center = Offset(18.997f, 27.4968f), radius = 15.8902f, tileMode = TileMode.Clamp),
                fillAlpha = 0.75f,
            ) {
                moveTo(21.13f, 16f)
                horizontalLineTo(7f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(0.71f)
                curveTo(4f, 23.43f, 8.21f, 26f, 14f, 26f)
                curveToRelative(5.16f, 0f, 9.06f, -2.15f, 9.85f, -5.15f)
                lineTo(21.13f, 16f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF7A41DC), start = Offset(10.85f, 3.6f), end = Offset(16.97f, 13.36f), tileMode = TileMode.Clamp),
            ) {
                moveTo(14f, 2f)
                arcToRelative(6f, 6f, 0f, true, true, 0f, 12f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFCD0F), 1f to Color(0xFFFE8401), start = Offset(16.03f, 11.97f), end = Offset(24.56f, 28.22f), tileMode = TileMode.Clamp),
            ) {
                moveToRelative(19.16f, 14.83f)
                lineToRelative(-5f, 9.99f)
                arcTo(1.5f, 1.5f, 0f, false, false, 15.5f, 27f)
                horizontalLineToRelative(10f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.34f, -2.18f)
                lineToRelative(-5f, -10f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.68f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF4A4A4A), 1f to Color(0xFF212121), start = Offset(19.17f, 17f), end = Offset(23.97f, 23.4f), tileMode = TileMode.Clamp),
            ) {
                moveTo(21f, 17.5f)
                verticalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                close()
                moveToRelative(-0.5f, 7.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                close()
            }
        }.build()
        return _PersonWarning28!!
    }

@Suppress("ObjectPropertyName")
private var _PersonWarning28: ImageVector? = null
