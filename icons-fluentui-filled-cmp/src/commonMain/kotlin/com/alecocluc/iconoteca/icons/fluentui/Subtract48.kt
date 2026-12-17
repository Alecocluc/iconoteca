package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Subtract48: ImageVector
    get() {
        if (_Subtract48 != null) {
            return _Subtract48!!
        }
        _Subtract48 = ImageVector.Builder(
            name = "Subtract48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 23.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(33f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 3f)
                horizontalLineToRelative(-33f)
                arcTo(1.5f, 1.5f, 0f, false, true, 6f, 23.5f)
                close()
            }
        }.build()
        return _Subtract48!!
    }

@Suppress("ObjectPropertyName")
private var _Subtract48: ImageVector? = null
