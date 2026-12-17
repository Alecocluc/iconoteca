package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextColorAccent16: ImageVector
    get() {
        if (_TextColorAccent16 != null) {
            return _TextColorAccent16!!
        }
        _TextColorAccent16 = ImageVector.Builder(
            name = "TextColorAccent16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.5f, 11.17f)
                curveToRelative(0f, -0.37f, 0.25f, -0.67f, 0.55f, -0.67f)
                horizontalLineToRelative(9.9f)
                curveToRelative(0.3f, 0f, 0.55f, 0.3f, 0.55f, 0.67f)
                verticalLineToRelative(2.66f)
                curveToRelative(0f, 0.37f, -0.25f, 0.67f, -0.55f, 0.67f)
                horizontalLineToRelative(-9.9f)
                curveToRelative(-0.3f, 0f, -0.55f, -0.3f, -0.55f, -0.67f)
                verticalLineToRelative(-2.66f)
                close()
            }
        }.build()
        return _TextColorAccent16!!
    }

@Suppress("ObjectPropertyName")
private var _TextColorAccent16: ImageVector? = null
