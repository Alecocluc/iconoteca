package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.PersonWarning32: ImageVector
    get() {
        if (_PersonWarning32 != null) {
            return _PersonWarning32!!
        }
        _PersonWarning32 = ImageVector.Builder(
            name = "PersonWarning32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF7A41DC), start = Offset(9.71f, 19.6f), end = Offset(13.58f, 31.98f), tileMode = TileMode.Clamp),
            ) {
                moveTo(23.56f, 18f)
                horizontalLineTo(7.5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 4f, 21.5f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 2.4f, 1.52f, 4.42f, 3.68f, 5.8f)
                arcTo(15.67f, 15.67f, 0f, false, false, 16f, 30f)
                curveToRelative(3.2f, 0f, 6.14f, -0.82f, 8.32f, -2.2f)
                arcToRelative(8.48f, 8.48f, 0f, false, false, 3f, -3.12f)
                lineTo(23.56f, 18f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0x00885EDB), 1f to Color(0xFFE362F8), start = Offset(16f, 16.57f), end = Offset(21.43f, 36.86f), tileMode = TileMode.Clamp),
            ) {
                moveTo(23.56f, 18f)
                horizontalLineTo(7.5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 4f, 21.5f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 2.4f, 1.52f, 4.42f, 3.68f, 5.8f)
                arcTo(15.67f, 15.67f, 0f, false, false, 16f, 30f)
                curveToRelative(3.2f, 0f, 6.14f, -0.82f, 8.32f, -2.2f)
                arcToRelative(8.48f, 8.48f, 0f, false, false, 3f, -3.12f)
                lineTo(23.56f, 18f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xBF0A1852), 1f to Color(0x000A1852), center = Offset(21.4987f, 31.505f), radius = 18.8163f, tileMode = TileMode.Clamp),
                fillAlpha = 0.75f,
            ) {
                moveTo(23.56f, 18f)
                horizontalLineTo(7.5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 4f, 21.5f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 2.4f, 1.52f, 4.42f, 3.68f, 5.8f)
                arcTo(15.67f, 15.67f, 0f, false, false, 16f, 30f)
                curveToRelative(3.2f, 0f, 6.14f, -0.82f, 8.32f, -2.2f)
                arcToRelative(8.48f, 8.48f, 0f, false, false, 3f, -3.12f)
                lineTo(23.56f, 18f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF7A41DC), start = Offset(12.33f, 3.86f), end = Offset(19.46f, 15.25f), tileMode = TileMode.Clamp),
            ) {
                moveTo(16f, 16f)
                arcToRelative(7f, 7f, 0f, true, false, 0f, -14f)
                arcToRelative(7f, 7f, 0f, false, false, 0f, 14f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFCD0F), 1f to Color(0xFFFE8401), start = Offset(17.84f, 13.16f), end = Offset(27.69f, 31.9f), tileMode = TileMode.Clamp),
            ) {
                moveToRelative(21.74f, 16.26f)
                lineToRelative(-6f, 11.3f)
                arcToRelative(2f, 2f, 0f, false, false, 1.76f, 2.94f)
                horizontalLineToRelative(11f)
                arcToRelative(2f, 2f, 0f, false, false, 1.76f, -2.94f)
                lineToRelative(-6f, -11.3f)
                arcToRelative(1.43f, 1.43f, 0f, false, false, -2.52f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF4A4A4A), 1f to Color(0xFF212121), start = Offset(20.33f, 19f), end = Offset(25.14f, 29.25f), tileMode = TileMode.Clamp),
            ) {
                moveTo(23.75f, 19.75f)
                verticalLineToRelative(5.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, 0f)
                verticalLineToRelative(-5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                close()
                moveTo(24f, 28f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
            }
        }.build()
        return _PersonWarning32!!
    }

@Suppress("ObjectPropertyName")
private var _PersonWarning32: ImageVector? = null
