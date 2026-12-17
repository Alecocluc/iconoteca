package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.ContactCard24: ImageVector
    get() {
        if (_ContactCard24 != null) {
            return _ContactCard24!!
        }
        _ContactCard24 = ImageVector.Builder(
            name = "ContactCard24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFB3E0FF), 1f to Color(0xFF8CD0FF), start = Offset(9.14f, 4f), end = Offset(14.31f, 19.95f), tileMode = TileMode.Clamp),
            ) {
                moveTo(19.75f, 4f)
                curveTo(20.99f, 4f, 22f, 5f, 22f, 6.25f)
                verticalLineToRelative(11.5f)
                curveTo(22f, 19f, 21f, 20f, 19.75f, 20f)
                horizontalLineTo(4.25f)
                curveTo(3.01f, 20f, 2f, 19f, 2f, 17.75f)
                verticalLineTo(6.25f)
                curveTo(2f, 5.01f, 3f, 4f, 4.25f, 4f)
                horizontalLineToRelative(15.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.45f to Color(0x00FF6CE8), 1f to Color(0xFFFF6CE8), start = Offset(15.1f, 5.97f), end = Offset(19.49f, 28.8f), tileMode = TileMode.Clamp),
                fillAlpha = 0.7f,
            ) {
                moveTo(19.75f, 4f)
                curveTo(20.99f, 4f, 22f, 5f, 22f, 6.25f)
                verticalLineToRelative(11.5f)
                curveTo(22f, 19f, 21f, 20f, 19.75f, 20f)
                horizontalLineTo(4.25f)
                curveTo(3.01f, 20f, 2f, 19f, 2f, 17.75f)
                verticalLineTo(6.25f)
                curveTo(2f, 5.01f, 3f, 4f, 4.25f, 4f)
                horizontalLineToRelative(15.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0078D4), 1f to Color(0xFF0067BF), start = Offset(14.96f, 8.92f), end = Offset(17.1f, 18.69f), tileMode = TileMode.Clamp),
            ) {
                moveTo(13.25f, 13f)
                horizontalLineToRelative(4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, 1.49f)
                horizontalLineToRelative(-4.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, -1.49f)
                horizontalLineToRelative(4.6f)
                horizontalLineToRelative(-4.5f)
                close()
                moveToRelative(0f, -3.5f)
                horizontalLineToRelative(4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, 1.5f)
                horizontalLineToRelative(-4.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, -1.5f)
                horizontalLineToRelative(4.6f)
                horizontalLineToRelative(-4.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF7A41DC), start = Offset(5.5f, 10.68f), end = Offset(6.69f, 15.92f), tileMode = TileMode.Clamp),
            ) {
                moveTo(9.75f, 12.5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(0.6f)
                curveToRelative(-0.17f, 1.11f, -1.1f, 1.65f, -2.5f, 1.65f)
                reflectiveCurveToRelative(-2.33f, -0.54f, -2.5f, -1.65f)
                verticalLineToRelative(-0.6f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(3.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF7A41DC), start = Offset(6.5f, 7.5f), end = Offset(8.74f, 11.34f), tileMode = TileMode.Clamp),
            ) {
                moveTo(8f, 8.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                close()
            }
        }.build()
        return _ContactCard24!!
    }

@Suppress("ObjectPropertyName")
private var _ContactCard24: ImageVector? = null
