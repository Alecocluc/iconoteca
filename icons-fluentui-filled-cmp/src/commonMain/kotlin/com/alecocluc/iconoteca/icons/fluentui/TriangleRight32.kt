package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TriangleRight32: ImageVector
    get() {
        if (_TriangleRight32 != null) {
            return _TriangleRight32!!
        }
        _TriangleRight32 = ImageVector.Builder(
            name = "TriangleRight32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(27.32f, 18.85f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 0f, -5.7f)
                lineTo(7.82f, 2.4f)
                arcTo(3.25f, 3.25f, 0f, false, false, 3f, 5.25f)
                verticalLineToRelative(21.5f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 4.82f, 2.84f)
                lineToRelative(19.5f, -10.74f)
                close()
            }
        }.build()
        return _TriangleRight32!!
    }

@Suppress("ObjectPropertyName")
private var _TriangleRight32: ImageVector? = null
