package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.KeyboardTab24: ImageVector
    get() {
        if (_KeyboardTab24 != null) {
            return _KeyboardTab24!!
        }
        _KeyboardTab24 = ImageVector.Builder(
            name = "KeyboardTab24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(18.2f, 11.3f)
                lineToRelative(-6.5f, -6.5f)
                arcToRelative(1f, 1f, 0f, false, false, -1.49f, 1.31f)
                lineToRelative(0.08f, 0.1f)
                lineTo(15.1f, 11f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 0.88f)
                verticalLineTo(12f)
                arcToRelative(1f, 1f, 0f, false, false, 0.88f, 1f)
                horizontalLineTo(15.1f)
                lineToRelative(-4.8f, 4.8f)
                arcToRelative(1f, 1f, 0f, false, false, -0.08f, 1.31f)
                lineToRelative(0.08f, 0.1f)
                arcToRelative(1f, 1f, 0f, false, false, 1.32f, 0.08f)
                lineToRelative(0.1f, -0.08f)
                lineToRelative(6.5f, -6.5f)
                arcToRelative(1f, 1f, 0f, false, false, 0.08f, -1.32f)
                lineToRelative(-0.08f, -0.1f)
                lineToRelative(-6.5f, -6.5f)
                lineToRelative(6.5f, 6.5f)
                close()
                moveToRelative(2.8f, 7.2f)
                verticalLineToRelative(-13f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(13f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                close()
            }
        }.build()
        return _KeyboardTab24!!
    }

@Suppress("ObjectPropertyName")
private var _KeyboardTab24: ImageVector? = null
