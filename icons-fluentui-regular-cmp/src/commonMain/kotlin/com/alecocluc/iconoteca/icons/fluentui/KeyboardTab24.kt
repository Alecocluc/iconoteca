package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.KeyboardTab24: ImageVector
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
                moveToRelative(18.03f, 11.47f)
                lineToRelative(-6.5f, -6.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.13f, 0.98f)
                lineToRelative(0.07f, 0.08f)
                lineToRelative(5.22f, 5.22f)
                horizontalLineTo(3.75f)
                curveToRelative(-0.38f, 0f, -0.7f, 0.28f, -0.74f, 0.65f)
                lineTo(3f, 12f)
                curveToRelative(0f, 0.38f, 0.28f, 0.7f, 0.65f, 0.74f)
                lineToRelative(0.1f, 0.01f)
                horizontalLineToRelative(11.94f)
                lineToRelative(-5.22f, 5.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.07f, 0.98f)
                lineToRelative(0.07f, 0.08f)
                curveToRelative(0.27f, 0.27f, 0.68f, 0.3f, 0.98f, 0.07f)
                lineToRelative(0.08f, -0.07f)
                lineToRelative(6.5f, -6.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.07f, -0.98f)
                lineToRelative(-0.07f, -0.08f)
                lineToRelative(-6.5f, -6.5f)
                lineToRelative(6.5f, 6.5f)
                close()
                moveTo(21f, 18.5f)
                verticalLineToRelative(-13f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(13f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                close()
            }
        }.build()
        return _KeyboardTab24!!
    }

@Suppress("ObjectPropertyName")
private var _KeyboardTab24: ImageVector? = null
