package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Flag20: ImageVector
    get() {
        if (_Flag20 != null) {
            return _Flag20!!
        }
        _Flag20 = ImageVector.Builder(
            name = "Flag20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 13f)
                horizontalLineToRelative(11.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.42f, -0.78f)
                lineTo(14.1f, 8f)
                lineToRelative(2.82f, -4.22f)
                arcTo(0.5f, 0.5f, 0f, false, false, 16.5f, 3f)
                horizontalLineToRelative(-12f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(13f)
                close()
            }
        }.build()
        return _Flag20!!
    }

@Suppress("ObjectPropertyName")
private var _Flag20: ImageVector? = null
