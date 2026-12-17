package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TriangleLeft32: ImageVector
    get() {
        if (_TriangleLeft32 != null) {
            return _TriangleLeft32!!
        }
        _TriangleLeft32 = ImageVector.Builder(
            name = "TriangleLeft32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.68f, 13.15f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 0f, 5.7f)
                lineToRelative(19.5f, 10.74f)
                arcTo(3.25f, 3.25f, 0f, false, false, 29f, 26.75f)
                verticalLineTo(5.25f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, -4.82f, -2.84f)
                lineTo(4.68f, 13.15f)
                close()
            }
        }.build()
        return _TriangleLeft32!!
    }

@Suppress("ObjectPropertyName")
private var _TriangleLeft32: ImageVector? = null
