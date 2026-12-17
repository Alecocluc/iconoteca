package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TriangleDown48: ImageVector
    get() {
        if (_TriangleDown48 != null) {
            return _TriangleDown48!!
        }
        _TriangleDown48 = ImageVector.Builder(
            name = "TriangleDown48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(27.53f, 40.77f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, -7.5f, -0.04f)
                lineTo(4.5f, 11.23f)
                arcTo(4.25f, 4.25f, 0f, false, true, 8.26f, 5f)
                horizontalLineToRelative(31.48f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, 3.74f, 6.27f)
                lineToRelative(-15.95f, 29.5f)
                close()
            }
        }.build()
        return _TriangleDown48!!
    }

@Suppress("ObjectPropertyName")
private var _TriangleDown48: ImageVector? = null
