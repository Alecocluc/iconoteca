package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Play32: ImageVector
    get() {
        if (_Play32 != null) {
            return _Play32!!
        }
        _Play32 = ImageVector.Builder(
            name = "Play32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.22f, 4.46f)
                arcTo(3.5f, 3.5f, 0f, false, false, 7f, 7.51f)
                verticalLineTo(24.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 5.23f, 3.04f)
                lineToRelative(15f, -8.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0f, -6.09f)
                lineToRelative(-15f, -8.49f)
                close()
            }
        }.build()
        return _Play32!!
    }

@Suppress("ObjectPropertyName")
private var _Play32: ImageVector? = null
