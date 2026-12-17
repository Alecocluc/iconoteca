package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Options20: ImageVector
    get() {
        if (_Options20 != null) {
            return _Options20!!
        }
        _Options20 = ImageVector.Builder(
            name = "Options20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.25f, 5f)
                horizontalLineToRelative(-2.36f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -4.78f, 0f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(7.36f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 4.78f, 0f)
                horizontalLineToRelative(2.36f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                close()
                moveToRelative(-14.5f, 8.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(2.36f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 4.78f, 0f)
                horizontalLineToRelative(7.36f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(9.89f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -4.78f, 0f)
                horizontalLineTo(2.75f)
                close()
            }
        }.build()
        return _Options20!!
    }

@Suppress("ObjectPropertyName")
private var _Options20: ImageVector? = null
