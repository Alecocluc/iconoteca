package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.ContactCard48: ImageVector
    get() {
        if (_ContactCard48 != null) {
            return _ContactCard48!!
        }
        _ContactCard48 = ImageVector.Builder(
            name = "ContactCard48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFB3E0FF), 1f to Color(0xFF8CD0FF), start = Offset(18.29f, 8f), end = Offset(28.62f, 39.89f), tileMode = TileMode.Clamp),
            ) {
                moveTo(4f, 12.25f)
                curveTo(4f, 9.9f, 5.9f, 8f, 8.25f, 8f)
                horizontalLineToRelative(31.5f)
                curveTo(42.1f, 8f, 44f, 9.9f, 44f, 12.25f)
                verticalLineToRelative(23.5f)
                curveTo(44f, 38.1f, 42.1f, 40f, 39.75f, 40f)
                horizontalLineTo(8.25f)
                arcTo(4.25f, 4.25f, 0f, false, true, 4f, 35.75f)
                verticalLineToRelative(-23.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.45f to Color(0x00FF6CE8), 1f to Color(0xFFFF6CE8), start = Offset(30.19f, 11.93f), end = Offset(38.97f, 57.58f), tileMode = TileMode.Clamp),
                fillAlpha = 0.7f,
            ) {
                moveTo(4f, 12.25f)
                curveTo(4f, 9.9f, 5.9f, 8f, 8.25f, 8f)
                horizontalLineToRelative(31.5f)
                curveTo(42.1f, 8f, 44f, 9.9f, 44f, 12.25f)
                verticalLineToRelative(23.5f)
                curveTo(44f, 38.1f, 42.1f, 40f, 39.75f, 40f)
                horizontalLineTo(8.25f)
                arcTo(4.25f, 4.25f, 0f, false, true, 4f, 35.75f)
                verticalLineToRelative(-23.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0078D4), 1f to Color(0xFF0067BF), start = Offset(29.91f, 17.9f), end = Offset(33.79f, 36.55f), tileMode = TileMode.Clamp),
            ) {
                moveTo(25f, 20.25f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(9.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineToRelative(-9.5f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                close()
                moveTo(26.25f, 26f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(9.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineToRelative(-9.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF7A41DC), start = Offset(11f, 21.36f), end = Offset(13.38f, 31.84f), tileMode = TileMode.Clamp),
            ) {
                moveTo(11f, 26.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(7f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(0.5f)
                reflectiveCurveToRelative(0f, 4f, -5f, 4f)
                reflectiveCurveToRelative(-5f, -4f, -5f, -4f)
                verticalLineToRelative(-0.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF7A41DC), start = Offset(13f, 15f), end = Offset(17.48f, 22.68f), tileMode = TileMode.Clamp),
            ) {
                moveTo(19f, 20f)
                arcToRelative(3f, 3f, 0f, true, true, -6f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, 6f, 0f)
                close()
            }
        }.build()
        return _ContactCard48!!
    }

@Suppress("ObjectPropertyName")
private var _ContactCard48: ImageVector? = null
