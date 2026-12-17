package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Triangle28: ImageVector
    get() {
        if (_Triangle28 != null) {
            return _Triangle28!!
        }
        _Triangle28 = ImageVector.Builder(
            name = "Triangle28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.97f, 4.16f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, -3.94f, 0f)
                lineTo(3.07f, 20.29f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5.25f, 24f)
                horizontalLineToRelative(17.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.18f, -3.71f)
                lineTo(15.97f, 4.16f)
                close()
            }
        }.build()
        return _Triangle28!!
    }

@Suppress("ObjectPropertyName")
private var _Triangle28: ImageVector? = null
