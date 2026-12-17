package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Subtract16: ImageVector
    get() {
        if (_Subtract16 != null) {
            return _Subtract16!!
        }
        _Subtract16 = ImageVector.Builder(
            name = "Subtract16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 8f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-9f)
                arcTo(0.5f, 0.5f, 0f, false, true, 3f, 8f)
                close()
            }
        }.build()
        return _Subtract16!!
    }

@Suppress("ObjectPropertyName")
private var _Subtract16: ImageVector? = null
