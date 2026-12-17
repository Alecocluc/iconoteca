package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.KeyboardOff20: ImageVector
    get() {
        if (_KeyboardOff20 != null) {
            return _KeyboardOff20!!
        }
        _KeyboardOff20 = ImageVector.Builder(
            name = "KeyboardOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.15f, 2.15f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(15f, 15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineTo(14.29f, 15f)
                horizontalLineTo(3.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 2f, 13.5f)
                verticalLineToRelative(-8f)
                curveToRelative(0f, -0.76f, 0.57f, -1.4f, 1.3f, -1.49f)
                lineTo(2.16f, 2.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
                moveTo(16.5f, 4f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(8f)
                curveToRelative(0f, 0.64f, -0.4f, 1.2f, -0.98f, 1.4f)
                lineToRelative(-0.9f, -0.9f)
                horizontalLineToRelative(0.38f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineTo(7.12f)
                lineToRelative(-1f, -1f)
                horizontalLineTo(16.5f)
                close()
                moveToRelative(-13f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(8f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(9.8f)
                lineToRelative(-1f, -1f)
                horizontalLineTo(5.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, -1f)
                horizontalLineToRelative(5.8f)
                lineTo(6.12f, 6.83f)
                curveToRelative(0.08f, 0.12f, 0.12f, 0.27f, 0.12f, 0.42f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -0.33f, -0.62f)
                lineTo(4.29f, 5f)
                horizontalLineTo(3.5f)
                close()
                moveTo(7f, 9f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, 1.5f)
                arcTo(0.75f, 0.75f, 0f, false, true, 7f, 9f)
                close()
                moveToRelative(6f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
                moveToRelative(-1.5f, -2.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
                moveToRelative(3f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
            }
        }.build()
        return _KeyboardOff20!!
    }

@Suppress("ObjectPropertyName")
private var _KeyboardOff20: ImageVector? = null
