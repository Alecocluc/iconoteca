package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.LockClosed24: ImageVector
    get() {
        if (_LockClosed24 != null) {
            return _LockClosed24!!
        }
        _LockClosed24 = ImageVector.Builder(
            name = "LockClosed24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFC205), 1f to Color(0xFFFB5937), start = Offset(9.71f, 0.95f), end = Offset(15.83f, 11.06f), tileMode = TileMode.Clamp),
            ) {
                moveTo(12f, 2f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(1.5f)
                horizontalLineToRelative(1.5f)
                verticalLineTo(6f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 5f, 0f)
                verticalLineToRelative(1.5f)
                horizontalLineTo(16f)
                verticalLineTo(6f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFF6F47), 1f to Color(0xFFFFCD0F), start = Offset(21.14f, 21.88f), end = Offset(6.54f, 8.28f), tileMode = TileMode.Clamp),
            ) {
                moveTo(20f, 10.25f)
                curveTo(20f, 8.45f, 18.54f, 7f, 16.75f, 7f)
                horizontalLineToRelative(-9.5f)
                arcTo(3.25f, 3.25f, 0f, false, false, 4f, 10.25f)
                verticalLineToRelative(7.5f)
                curveTo(4f, 19.55f, 5.46f, 21f, 7.25f, 21f)
                horizontalLineToRelative(9.5f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineToRelative(-7.5f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFF944600), 1f to Color(0xFFCD8E02), center = Offset(12.749f, 15.4976f), radius = 5.4601f, tileMode = TileMode.Clamp),
            ) {
                moveTo(12f, 15.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                close()
            }
        }.build()
        return _LockClosed24!!
    }

@Suppress("ObjectPropertyName")
private var _LockClosed24: ImageVector? = null
