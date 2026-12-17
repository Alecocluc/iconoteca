package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TriangleDown32: ImageVector
    get() {
        if (_TriangleDown32 != null) {
            return _TriangleDown32!!
        }
        _TriangleDown32 = ImageVector.Builder(
            name = "TriangleDown32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.15f, 27.32f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 5.7f, 0f)
                lineToRelative(10.74f, -19.5f)
                arcTo(3.25f, 3.25f, 0f, false, false, 26.75f, 3f)
                horizontalLineTo(5.25f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, -2.84f, 4.82f)
                lineToRelative(10.74f, 19.5f)
                close()
            }
        }.build()
        return _TriangleDown32!!
    }

@Suppress("ObjectPropertyName")
private var _TriangleDown32: ImageVector? = null
