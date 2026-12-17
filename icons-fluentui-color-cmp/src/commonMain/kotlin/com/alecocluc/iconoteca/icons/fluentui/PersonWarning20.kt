package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.PersonWarning20: ImageVector
    get() {
        if (_PersonWarning20 != null) {
            return _PersonWarning20!!
        }
        _PersonWarning20 = ImageVector.Builder(
            name = "PersonWarning20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF7A41DC), start = Offset(5.33f, 11.93f), end = Offset(7.59f, 19.15f), tileMode = TileMode.Clamp),
            ) {
                moveTo(4f, 11f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                curveToRelative(0f, 1.7f, 0.83f, 2.97f, 2.13f, 3.8f)
                arcTo(9.14f, 9.14f, 0f, false, false, 9f, 18f)
                curveToRelative(1.85f, 0f, 3.58f, -0.39f, 4.87f, -1.2f)
                arcTo(4.35f, 4.35f, 0f, false, false, 16f, 13f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(4f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0x00885EDB), 1f to Color(0xFFE362F8), start = Offset(9f, 10.17f), end = Offset(12.17f, 22f), tileMode = TileMode.Clamp),
            ) {
                moveTo(4f, 11f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                curveToRelative(0f, 1.7f, 0.83f, 2.97f, 2.13f, 3.8f)
                arcTo(9.14f, 9.14f, 0f, false, false, 9f, 18f)
                curveToRelative(1.85f, 0f, 3.58f, -0.39f, 4.87f, -1.2f)
                arcTo(4.35f, 4.35f, 0f, false, false, 16f, 13f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(4f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xBF0A1852), 1f to Color(0x000A1852), center = Offset(13f, 19f), radius = 10.7703f, tileMode = TileMode.Clamp),
                fillAlpha = 0.75f,
            ) {
                moveTo(4f, 11f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                curveToRelative(0f, 1.7f, 0.83f, 2.97f, 2.13f, 3.8f)
                arcTo(9.14f, 9.14f, 0f, false, false, 9f, 18f)
                curveToRelative(1.85f, 0f, 3.58f, -0.39f, 4.87f, -1.2f)
                arcTo(4.35f, 4.35f, 0f, false, false, 16f, 13f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(4f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF7A41DC), start = Offset(6.9f, 3.06f), end = Offset(10.98f, 9.57f), tileMode = TileMode.Clamp),
            ) {
                moveTo(9f, 2f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFCD0F), 1f to Color(0xFFFE8401), start = Offset(11.41f, 8.59f), end = Offset(17.31f, 19.84f), tileMode = TileMode.Clamp),
            ) {
                moveToRelative(13.6f, 10.55f)
                lineToRelative(-3.5f, 7f)
                arcTo(1f, 1f, 0f, false, false, 11f, 19f)
                horizontalLineToRelative(7f)
                arcToRelative(1f, 1f, 0f, false, false, 0.9f, -1.45f)
                lineToRelative(-3.5f, -7f)
                arcToRelative(1f, 1f, 0f, false, false, -1.8f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF4A4A4A), 1f to Color(0xFF212121), start = Offset(13.16f, 11.99f), end = Offset(16.37f, 17.7f), tileMode = TileMode.Clamp),
            ) {
                moveTo(15f, 12.5f)
                verticalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                verticalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                close()
                moveToRelative(-0.5f, 5.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                close()
            }
        }.build()
        return _PersonWarning20!!
    }

@Suppress("ObjectPropertyName")
private var _PersonWarning20: ImageVector? = null
