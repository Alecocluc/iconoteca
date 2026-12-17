package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.EqualOff20: ImageVector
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
                lineTo(5.79f, 6.5f)
                horizontalLineTo(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(3.54f)
                lineToRelative(3.5f, 3.5f)
                horizontalLineTo(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(8.54f)
                lineToRelative(4.86f, 4.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-15f, -15f)
                close()
                moveToRelative(10.77f, 9.35f)
                lineToRelative(1.5f, 1.5f)
                horizontalLineToRelative(1.13f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-2.63f)
                close()
                moveToRelative(-5f, -5f)
                lineToRelative(1.5f, 1.5f)
                horizontalLineToRelative(6.13f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(8.62f)
                close()
            }
        }.build()
        return _EqualOff20!!
    }

@Suppress("ObjectPropertyName")
private var _EqualOff20: ImageVector? = null
