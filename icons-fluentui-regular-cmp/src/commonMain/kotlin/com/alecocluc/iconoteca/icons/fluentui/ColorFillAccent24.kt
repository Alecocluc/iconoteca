package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ColorFillAccent24: ImageVector
    get() {
        if (_ColorFillAccent24 != null) {
            return _ColorFillAccent24!!
        }
        _ColorFillAccent24 = ImageVector.Builder(
            name = "ColorFillAccent24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.05f, 15f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3.45f, 3f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3.44f, -2.94f)
                arcTo(1.5f, 1.5f, 0f, false, true, 21f, 16.5f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-15f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 19.5f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(3.09f)
                arcToRelative(3f, 3f, 0f, false, false, 4.05f, 0f)
                horizontalLineToRelative(1.41f)
                close()
            }
        }.build()
        return _ColorFillAccent24!!
    }

@Suppress("ObjectPropertyName")
private var _ColorFillAccent24: ImageVector? = null
