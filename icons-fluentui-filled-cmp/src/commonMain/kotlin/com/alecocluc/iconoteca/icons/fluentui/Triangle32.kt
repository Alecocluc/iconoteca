package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Triangle32: ImageVector
    get() {
        if (_Triangle32 != null) {
            return _Triangle32!!
        }
        _Triangle32 = ImageVector.Builder(
            name = "Triangle32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.85f, 4.68f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, -5.7f, 0f)
                lineTo(2.4f, 24.18f)
                arcTo(3.25f, 3.25f, 0f, false, false, 5.25f, 29f)
                horizontalLineToRelative(21.5f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 2.84f, -4.82f)
                lineTo(18.85f, 4.68f)
                close()
            }
        }.build()
        return _Triangle32!!
    }

@Suppress("ObjectPropertyName")
private var _Triangle32: ImageVector? = null
