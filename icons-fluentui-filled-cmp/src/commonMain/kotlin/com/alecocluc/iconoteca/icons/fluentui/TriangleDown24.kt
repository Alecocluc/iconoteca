package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TriangleDown24: ImageVector
    get() {
        if (_TriangleDown24 != null) {
            return _TriangleDown24!!
        }
        _TriangleDown24 = ImageVector.Builder(
            name = "TriangleDown24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.25f, 3f)
                arcTo(2.25f, 2.25f, 0f, false, false, 2.3f, 6.37f)
                lineToRelative(7.75f, 13.5f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 3.9f, 0f)
                lineToRelative(7.74f, -13.5f)
                arcTo(2.25f, 2.25f, 0f, false, false, 19.74f, 3f)
                horizontalLineTo(4.25f)
                close()
            }
        }.build()
        return _TriangleDown24!!
    }

@Suppress("ObjectPropertyName")
private var _TriangleDown24: ImageVector? = null
