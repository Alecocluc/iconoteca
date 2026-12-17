package com.alecocluc.iconoteca.icons.codicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Codicons.DiffRemoved: ImageVector
    get() {
        if (_DiffRemoved != null) {
            return _DiffRemoved!!
        }
        _DiffRemoved = ImageVector.Builder(
            name = "DiffRemoved",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.5f, 1f)
                horizontalLineTo(3.5f)
                curveTo(2.122f, 1f, 1f, 2.122f, 1f, 3.5f)
                verticalLineTo(11.5f)
                curveTo(1f, 12.878f, 2.122f, 14f, 3.5f, 14f)
                horizontalLineTo(11.5f)
                curveTo(12.878f, 14f, 14f, 12.878f, 14f, 11.5f)
                verticalLineTo(3.5f)
                curveTo(14f, 2.122f, 12.878f, 1f, 11.5f, 1f)
                close()
                moveTo(13f, 11.5f)
                curveTo(13f, 12.327f, 12.327f, 13f, 11.5f, 13f)
                horizontalLineTo(3.5f)
                curveTo(2.673f, 13f, 2f, 12.327f, 2f, 11.5f)
                verticalLineTo(3.5f)
                curveTo(2f, 2.673f, 2.673f, 2f, 3.5f, 2f)
                horizontalLineTo(11.5f)
                curveTo(12.327f, 2f, 13f, 2.673f, 13f, 3.5f)
                verticalLineTo(11.5f)
                close()
                moveTo(11f, 7.5f)
                curveTo(11f, 7.776f, 10.776f, 8f, 10.5f, 8f)
                horizontalLineTo(4.5f)
                curveTo(4.224f, 8f, 4f, 7.776f, 4f, 7.5f)
                curveTo(4f, 7.224f, 4.224f, 7f, 4.5f, 7f)
                horizontalLineTo(10.5f)
                curveTo(10.776f, 7f, 11f, 7.224f, 11f, 7.5f)
                close()
            }
        }.build()
        return _DiffRemoved!!
    }

@Suppress("ObjectPropertyName")
private var _DiffRemoved: ImageVector? = null
