package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TriangleLeft48: ImageVector
    get() {
        if (_TriangleLeft48 != null) {
            return _TriangleLeft48!!
        }
        _TriangleLeft48 = ImageVector.Builder(
            name = "TriangleLeft48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.23f, 27.53f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, 0.04f, -7.5f)
                lineTo(36.77f, 4.5f)
                arcTo(4.25f, 4.25f, 0f, false, true, 43f, 8.26f)
                verticalLineToRelative(31.48f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, -6.27f, 3.74f)
                lineTo(7.23f, 27.53f)
                close()
            }
        }.build()
        return _TriangleLeft48!!
    }

@Suppress("ObjectPropertyName")
private var _TriangleLeft48: ImageVector? = null
