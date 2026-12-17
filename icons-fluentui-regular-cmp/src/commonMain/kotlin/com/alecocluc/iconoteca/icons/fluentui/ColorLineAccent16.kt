package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ColorLineAccent16: ImageVector
    get() {
        if (_ColorLineAccent16 != null) {
            return _ColorLineAccent16!!
        }
        _ColorLineAccent16 = ImageVector.Builder(
            name = "ColorLineAccent16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 11.41f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, 1.97f, 0.78f)
                lineToRelative(2.4f, -0.66f)
                curveToRelative(0.38f, -0.1f, 0.75f, -0.29f, 1.07f, -0.53f)
                horizontalLineToRelative(6.06f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-11f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.09f)
                close()
            }
        }.build()
        return _ColorLineAccent16!!
    }

@Suppress("ObjectPropertyName")
private var _ColorLineAccent16: ImageVector? = null
