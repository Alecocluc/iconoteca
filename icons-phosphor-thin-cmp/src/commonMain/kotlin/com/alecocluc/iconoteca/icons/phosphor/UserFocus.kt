package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.UserFocus: ImageVector
    get() {
        if (_UserFocus != null) {
            return _UserFocus!!
        }
        _UserFocus = ImageVector.Builder(
            name = "UserFocus",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220f, 48f)
                verticalLineTo(76f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(180f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(28f)
                arcTo(12f, 12f, 0f, false, true, 220f, 48f)
                close()
                moveToRelative(-4f, 128f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(28f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(180f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(28f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(180f)
                arcTo(4f, 4f, 0f, false, false, 216f, 176f)
                close()
                moveTo(76f, 212f)
                horizontalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(180f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineToRelative(28f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(76f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveTo(40f, 80f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(76f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(48f)
                arcTo(12f, 12f, 0f, false, false, 36f, 48f)
                verticalLineTo(76f)
                arcTo(4f, 4f, 0f, false, false, 40f, 80f)
                close()
                moveToRelative(136f, 92f)
                arcToRelative(4f, 4f, 0f, false, true, -3.2f, -1.6f)
                arcToRelative(56f, 56f, 0f, false, false, -89.6f, 0f)
                arcToRelative(4f, 4f, 0f, true, true, -6.4f, -4.8f)
                arcToRelative(63.65f, 63.65f, 0f, false, true, 32.5f, -22.85f)
                arcToRelative(36f, 36f, 0f, true, true, 37.4f, 0f)
                arcToRelative(63.65f, 63.65f, 0f, false, true, 32.5f, 22.85f)
                arcTo(4f, 4f, 0f, false, true, 176f, 172f)
                close()
                moveToRelative(-48f, -32f)
                arcToRelative(28f, 28f, 0f, true, false, -28f, -28f)
                arcTo(28f, 28f, 0f, false, false, 128f, 140f)
                close()
            }
        }.build()
        return _UserFocus!!
    }

@Suppress("ObjectPropertyName")
private var _UserFocus: ImageVector? = null
