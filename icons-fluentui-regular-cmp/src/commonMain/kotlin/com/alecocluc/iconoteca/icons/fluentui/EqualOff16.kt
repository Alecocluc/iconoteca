package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.EqualOff16: ImageVector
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
                lineTo(4.29f, 5f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(2.8f)
                lineToRelative(4f, 4f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(7.8f)
                close()
                moveToRelative(1.82f, -1f)
                lineToRelative(1f, 1f)
                horizontalLineToRelative(0.38f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-1.38f)
                close()
                moveToRelative(-5f, -5f)
                lineToRelative(1f, 1f)
                horizontalLineToRelative(5.38f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(7.12f)
                close()
            }
        }.build()
        return _EqualOff16!!
    }

@Suppress("ObjectPropertyName")
private var _EqualOff16: ImageVector? = null
