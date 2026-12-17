package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.ContactCard32: ImageVector
    get() {
        if (_ContactCard32 != null) {
            return _ContactCard32!!
        }
        _ContactCard32 = ImageVector.Builder(
            name = "ContactCard32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFB3E0FF), 1f to Color(0xFF8CD0FF), start = Offset(12f, 4f), end = Offset(20.19f, 27.59f), tileMode = TileMode.Clamp),
            ) {
                moveTo(2f, 7.25f)
                curveTo(2f, 5.45f, 3.46f, 4f, 5.25f, 4f)
                horizontalLineToRelative(21.5f)
                curveTo(28.55f, 4f, 30f, 5.46f, 30f, 7.25f)
                verticalLineToRelative(17.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(5.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 2f, 24.75f)
                verticalLineTo(7.25f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.45f to Color(0x00FF6CE8), 1f to Color(0xFFFF6CE8), start = Offset(20.33f, 6.95f), end = Offset(27.35f, 41.01f), tileMode = TileMode.Clamp),
                fillAlpha = 0.7f,
            ) {
                moveTo(2f, 7.25f)
                curveTo(2f, 5.45f, 3.46f, 4f, 5.25f, 4f)
                horizontalLineToRelative(21.5f)
                curveTo(28.55f, 4f, 30f, 5.46f, 30f, 7.25f)
                verticalLineToRelative(17.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(5.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 2f, 24.75f)
                verticalLineTo(7.25f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0078D4), 1f to Color(0xFF0067BF), start = Offset(21.27f, 11.19f), end = Offset(24.41f, 24.81f), tileMode = TileMode.Clamp),
            ) {
                moveTo(18f, 13f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 2f)
                horizontalLineToRelative(-6f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
                moveToRelative(1f, 4f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                horizontalLineToRelative(-6f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF7A41DC), start = Offset(7f, 12.97f), end = Offset(9.06f, 21.66f), tileMode = TileMode.Clamp),
            ) {
                moveTo(7f, 17.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                curveToRelative(0f, 0f, 0f, 3.5f, -4f, 3.5f)
                reflectiveCurveToRelative(-4f, -3.5f, -4f, -3.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF7A41DC), start = Offset(9f, 9.67f), end = Offset(11.99f, 14.79f), tileMode = TileMode.Clamp),
            ) {
                moveTo(13f, 13f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                close()
            }
        }.build()
        return _ContactCard32!!
    }

@Suppress("ObjectPropertyName")
private var _ContactCard32: ImageVector? = null
