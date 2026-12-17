package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextColorAccent20: ImageVector
    get() {
        if (_TextColorAccent20 != null) {
            return _TextColorAccent20!!
        }
        _TextColorAccent20 = ImageVector.Builder(
            name = "TextColorAccent20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.5f, 13.13f)
                curveToRelative(0f, -0.35f, 0.24f, -0.63f, 0.54f, -0.63f)
                horizontalLineToRelative(11.92f)
                curveToRelative(0.3f, 0f, 0.54f, 0.28f, 0.54f, 0.63f)
                verticalLineToRelative(3.74f)
                curveToRelative(0f, 0.35f, -0.24f, 0.63f, -0.54f, 0.63f)
                horizontalLineTo(4.04f)
                curveToRelative(-0.3f, 0f, -0.54f, -0.28f, -0.54f, -0.63f)
                verticalLineToRelative(-3.75f)
                close()
            }
        }.build()
        return _TextColorAccent20!!
    }

@Suppress("ObjectPropertyName")
private var _TextColorAccent20: ImageVector? = null
