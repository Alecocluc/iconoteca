package com.alecocluc.iconoteca.icons.codicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Codicons.LayoutCentered: ImageVector
    get() {
        if (_LayoutCentered != null) {
            return _LayoutCentered!!
        }
        _LayoutCentered = ImageVector.Builder(
            name = "LayoutCentered",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.5f, 1f)
                horizontalLineTo(12.5f)
                curveTo(13.879f, 1f, 15f, 2.121f, 15f, 3.5f)
                verticalLineTo(12.5f)
                curveTo(15f, 13.879f, 13.879f, 15f, 12.5f, 15f)
                horizontalLineTo(3.5f)
                curveTo(2.121f, 15f, 1f, 13.879f, 1f, 12.5f)
                verticalLineTo(3.5f)
                curveTo(1f, 2.121f, 2.121f, 1f, 3.5f, 1f)
                close()
                moveTo(2f, 3.5f)
                verticalLineTo(12.5f)
                curveTo(2f, 13.327f, 2.673f, 14f, 3.5f, 14f)
                horizontalLineTo(6f)
                verticalLineTo(2f)
                horizontalLineTo(3.5f)
                curveTo(2.673f, 2f, 2f, 2.673f, 2f, 3.5f)
                close()
                moveTo(12.5f, 14f)
                curveTo(13.327f, 14f, 14f, 13.327f, 14f, 12.5f)
                verticalLineTo(3.5f)
                curveTo(14f, 2.673f, 13.327f, 2f, 12.5f, 2f)
                horizontalLineTo(10f)
                verticalLineTo(14f)
                horizontalLineTo(12.5f)
                close()
            }
        }.build()
        return _LayoutCentered!!
    }

@Suppress("ObjectPropertyName")
private var _LayoutCentered: ImageVector? = null
