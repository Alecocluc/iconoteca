package com.alecocluc.iconoteca.icons.codicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Codicons.DiffModified: ImageVector
    get() {
        if (_DiffModified != null) {
            return _DiffModified!!
        }
        _DiffModified = ImageVector.Builder(
            name = "DiffModified",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 7.5f)
                curveTo(11f, 9.43f, 9.43f, 11f, 7.5f, 11f)
                curveTo(5.57f, 11f, 4f, 9.43f, 4f, 7.5f)
                curveTo(4f, 5.57f, 5.57f, 4f, 7.5f, 4f)
                curveTo(9.43f, 4f, 11f, 5.57f, 11f, 7.5f)
                close()
                moveTo(14f, 3.5f)
                verticalLineTo(11.5f)
                curveTo(14f, 12.878f, 12.878f, 14f, 11.5f, 14f)
                horizontalLineTo(3.5f)
                curveTo(2.122f, 14f, 1f, 12.878f, 1f, 11.5f)
                verticalLineTo(3.5f)
                curveTo(1f, 2.122f, 2.122f, 1f, 3.5f, 1f)
                horizontalLineTo(11.5f)
                curveTo(12.878f, 1f, 14f, 2.122f, 14f, 3.5f)
                close()
                moveTo(13f, 3.5f)
                curveTo(13f, 2.673f, 12.327f, 2f, 11.5f, 2f)
                horizontalLineTo(3.5f)
                curveTo(2.673f, 2f, 2f, 2.673f, 2f, 3.5f)
                verticalLineTo(11.5f)
                curveTo(2f, 12.327f, 2.673f, 13f, 3.5f, 13f)
                horizontalLineTo(11.5f)
                curveTo(12.327f, 13f, 13f, 12.327f, 13f, 11.5f)
                verticalLineTo(3.5f)
                close()
            }
        }.build()
        return _DiffModified!!
    }

@Suppress("ObjectPropertyName")
private var _DiffModified: ImageVector? = null
