package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.EqualOff16: ImageVector
    get() {
        if (_EqualOff16 != null) {
            return _EqualOff16!!
        }
        _EqualOff16 = ImageVector.Builder(
            name = "EqualOff16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(10.3f, 11f)
                lineToRelative(3.85f, 3.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-13f, -13f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineTo(3.79f, 4.5f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(2.54f)
                lineToRelative(3.5f, 3.5f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(7.54f)
                close()
                moveToRelative(1.32f, -1.5f)
                lineToRelative(1.5f, 1.5f)
                horizontalLineToRelative(0.13f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-1.63f)
                close()
                moveToRelative(-5f, -5f)
                lineTo(8.12f, 6f)
                horizontalLineToRelative(5.13f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(6.62f)
                close()
            }
        }.build()
        return _EqualOff16!!
    }

@Suppress("ObjectPropertyName")
private var _EqualOff16: ImageVector? = null
