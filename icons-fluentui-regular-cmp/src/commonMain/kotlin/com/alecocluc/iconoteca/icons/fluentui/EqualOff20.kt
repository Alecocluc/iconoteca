package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.EqualOff20: ImageVector
    get() {
        if (_EqualOff20 != null) {
            return _EqualOff20!!
        }
        _EqualOff20 = ImageVector.Builder(
            name = "EqualOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.85f, 2.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineTo(6.29f, 7f)
                horizontalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(3.8f)
                lineToRelative(4f, 4f)
                horizontalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(8.8f)
                lineToRelative(4.85f, 4.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-15f, -15f)
                close()
                moveTo(14.12f, 12f)
                lineToRelative(1f, 1f)
                horizontalLineToRelative(1.38f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-2.38f)
                close()
                moveToRelative(-5f, -5f)
                lineToRelative(1f, 1f)
                horizontalLineToRelative(6.38f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(9.12f)
                close()
            }
        }.build()
        return _EqualOff20!!
    }

@Suppress("ObjectPropertyName")
private var _EqualOff20: ImageVector? = null
