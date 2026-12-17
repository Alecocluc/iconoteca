package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MicLink32: ImageVector
    get() {
        if (_MicLink32 != null) {
            return _MicLink32!!
        }
        _MicLink32 = ImageVector.Builder(
            name = "MicLink32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 2f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(8f)
                arcToRelative(6f, 6f, 0f, false, false, 7.78f, 5.73f)
                arcToRelative(6f, 6f, 0f, false, true, 2.44f, -1.46f)
                arcTo(5.98f, 5.98f, 0f, false, false, 21f, 16f)
                verticalLineTo(8f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, -6f)
                close()
                moveToRelative(0f, 22f)
                horizontalLineToRelative(0.34f)
                arcToRelative(5.99f, 5.99f, 0f, false, false, 0.62f, 5.26f)
                arcTo(1f, 1f, 0f, false, true, 14f, 29f)
                verticalLineToRelative(-3.05f)
                arcTo(10f, 10f, 0f, false, true, 5f, 16f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                close()
                moveToRelative(10f, -8f)
                curveToRelative(0f, 1.42f, -0.3f, 2.78f, -0.83f, 4f)
                horizontalLineToRelative(-2.24f)
                arcTo(7.96f, 7.96f, 0f, false, false, 23f, 16f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                close()
                moveToRelative(-6f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(8f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                verticalLineToRelative(8f)
                close()
                moveToRelative(3.5f, 6.5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(21f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 0f, 9f)
                horizontalLineToRelative(0.5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(21f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, -5f)
                horizontalLineToRelative(0.5f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                close()
                moveToRelative(4f, -1f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(0.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, 5f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(0.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 0f, -9f)
                horizontalLineToRelative(-0.5f)
                close()
                moveToRelative(-5f, 3.5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-5f)
                close()
            }
        }.build()
        return _MicLink32!!
    }

@Suppress("ObjectPropertyName")
private var _MicLink32: ImageVector? = null
