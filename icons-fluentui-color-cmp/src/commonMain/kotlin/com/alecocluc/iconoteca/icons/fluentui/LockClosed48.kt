package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.LockClosed48: ImageVector
    get() {
        if (_LockClosed48 != null) {
            return _LockClosed48!!
        }
        _LockClosed48 = ImageVector.Builder(
            name = "LockClosed48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFC205), 1f to Color(0xFFFB5937), start = Offset(19.43f, 1.9f), end = Offset(31.67f, 22.11f), tileMode = TileMode.Clamp),
            ) {
                moveTo(16f, 12f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(2.5f)
                verticalLineToRelative(-3f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 11f, 0f)
                verticalLineToRelative(3f)
                horizontalLineTo(32f)
                verticalLineToRelative(-3f)
                arcToRelative(8f, 8f, 0f, true, false, -16f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFF6F47), 1f to Color(0xFFFFCD0F), start = Offset(42.29f, 43.75f), end = Offset(13.08f, 16.56f), tileMode = TileMode.Clamp),
            ) {
                moveTo(40f, 20.25f)
                curveTo(40f, 16.8f, 37.2f, 14f, 33.75f, 14f)
                horizontalLineToRelative(-19.5f)
                arcTo(6.25f, 6.25f, 0f, false, false, 8f, 20.25f)
                verticalLineToRelative(15.5f)
                curveTo(8f, 39.2f, 10.8f, 42f, 14.25f, 42f)
                horizontalLineToRelative(19.5f)
                curveTo(37.2f, 42f, 40f, 39.2f, 40f, 35.75f)
                verticalLineToRelative(-15.5f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFF944600), 1f to Color(0xFFCD8E02), center = Offset(25.4981f, 30.9951f), radius = 10.9202f, tileMode = TileMode.Clamp),
            ) {
                moveTo(27f, 28f)
                arcToRelative(3f, 3f, 0f, true, true, -6f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, 6f, 0f)
                close()
            }
        }.build()
        return _LockClosed48!!
    }

@Suppress("ObjectPropertyName")
private var _LockClosed48: ImageVector? = null
