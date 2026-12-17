package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Triangle24: ImageVector
    get() {
        if (_Triangle24 != null) {
            return _Triangle24!!
        }
        _Triangle24 = ImageVector.Builder(
            name = "Triangle24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.3f, 16.63f)
                arcTo(2.25f, 2.25f, 0f, false, false, 4.25f, 20f)
                horizontalLineToRelative(15.5f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 1.94f, -3.37f)
                lineToRelative(-7.74f, -13.5f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, -3.9f, 0f)
                lineTo(2.3f, 16.63f)
                close()
            }
        }.build()
        return _Triangle24!!
    }

@Suppress("ObjectPropertyName")
private var _Triangle24: ImageVector? = null
