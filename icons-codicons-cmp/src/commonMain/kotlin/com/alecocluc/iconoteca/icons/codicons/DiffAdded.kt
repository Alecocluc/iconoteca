package com.alecocluc.iconoteca.icons.codicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Codicons.DiffAdded: ImageVector
    get() {
        if (_DiffAdded != null) {
            return _DiffAdded!!
        }
        _DiffAdded = ImageVector.Builder(
            name = "DiffAdded",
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
                horizontalLineTo(8f)
                verticalLineTo(10.5f)
                curveTo(8f, 10.776f, 7.776f, 11f, 7.5f, 11f)
                curveTo(7.224f, 11f, 7f, 10.776f, 7f, 10.5f)
                verticalLineTo(8f)
                horizontalLineTo(4.5f)
                curveTo(4.224f, 8f, 4f, 7.776f, 4f, 7.5f)
                curveTo(4f, 7.224f, 4.224f, 7f, 4.5f, 7f)
                horizontalLineTo(7f)
                verticalLineTo(4.5f)
                curveTo(7f, 4.224f, 7.224f, 4f, 7.5f, 4f)
                curveTo(7.776f, 4f, 8f, 4.224f, 8f, 4.5f)
                verticalLineTo(7f)
                horizontalLineTo(10.5f)
                curveTo(10.776f, 7f, 11f, 7.224f, 11f, 7.5f)
                close()
            }
        }.build()
        return _DiffAdded!!
    }

@Suppress("ObjectPropertyName")
private var _DiffAdded: ImageVector? = null
