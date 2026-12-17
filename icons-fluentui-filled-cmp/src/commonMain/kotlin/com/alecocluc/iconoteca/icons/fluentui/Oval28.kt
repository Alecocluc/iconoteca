package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Oval28: ImageVector
    get() {
        if (_Oval28 != null) {
            return _Oval28!!
        }
        _Oval28 = ImageVector.Builder(
            name = "Oval28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 14f)
                arcToRelative(9f, 9f, 0f, false, true, 9f, -9f)
                horizontalLineToRelative(6f)
                arcToRelative(9f, 9f, 0f, true, true, 0f, 18f)
                horizontalLineToRelative(-6f)
                arcToRelative(9f, 9f, 0f, false, true, -9f, -9f)
                close()
            }
        }.build()
        return _Oval28!!
    }

@Suppress("ObjectPropertyName")
private var _Oval28: ImageVector? = null
