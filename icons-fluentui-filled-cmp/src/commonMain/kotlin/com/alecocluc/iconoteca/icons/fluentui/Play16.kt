package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Play16: ImageVector
    get() {
        if (_Play16 != null) {
            return _Play16!!
        }
        _Play16 = ImageVector.Builder(
            name = "Play16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.24f, 2.2f)
                arcTo(1.5f, 1.5f, 0f, false, false, 4f, 3.5f)
                verticalLineToRelative(9f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.24f, 1.3f)
                lineToRelative(8f, -4.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -2.6f)
                lineToRelative(-8f, -4.5f)
                close()
            }
        }.build()
        return _Play16!!
    }

@Suppress("ObjectPropertyName")
private var _Play16: ImageVector? = null
