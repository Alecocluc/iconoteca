package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ColorLineAccent20: ImageVector
    get() {
        if (_ColorLineAccent20 != null) {
            return _ColorLineAccent20!!
        }
        _ColorLineAccent20 = ImageVector.Builder(
            name = "ColorLineAccent20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.1f, 13f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.77f, 0.95f)
                lineToRelative(3.1f, -0.76f)
                lineToRelative(0.22f, -0.07f)
                horizontalLineToRelative(0.02f)
                lineToRelative(0.26f, -0.12f)
                horizontalLineTo(16f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineToRelative(-2f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(0.1f)
                close()
            }
        }.build()
        return _ColorLineAccent20!!
    }

@Suppress("ObjectPropertyName")
private var _ColorLineAccent20: ImageVector? = null
