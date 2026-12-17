package com.alecocluc.iconoteca.icons.codicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Codicons.LayoutPanelLeft: ImageVector
    get() {
        if (_LayoutPanelLeft != null) {
            return _LayoutPanelLeft!!
        }
        _LayoutPanelLeft = ImageVector.Builder(
            name = "LayoutPanelLeft",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1f, 3.5f)
                verticalLineTo(12.5f)
                curveTo(1f, 13.879f, 2.122f, 15f, 3.5f, 15f)
                horizontalLineTo(12.5f)
                curveTo(13.878f, 15f, 15f, 13.879f, 15f, 12.5f)
                verticalLineTo(3.5f)
                curveTo(15f, 2.122f, 13.878f, 1f, 12.5f, 1f)
                horizontalLineTo(3.5f)
                curveTo(2.122f, 1f, 1f, 2.122f, 1f, 3.5f)
                close()
                moveTo(9f, 2f)
                verticalLineTo(10f)
                horizontalLineTo(2f)
                verticalLineTo(3.5f)
                curveTo(2f, 2.673f, 2.673f, 2f, 3.5f, 2f)
                horizontalLineTo(9f)
                close()
                moveTo(10f, 2f)
                horizontalLineTo(12.5f)
                curveTo(13.327f, 2f, 14f, 2.673f, 14f, 3.5f)
                verticalLineTo(12.5f)
                curveTo(14f, 13.327f, 13.327f, 14f, 12.5f, 14f)
                horizontalLineTo(10f)
                verticalLineTo(2f)
                close()
            }
        }.build()
        return _LayoutPanelLeft!!
    }

@Suppress("ObjectPropertyName")
private var _LayoutPanelLeft: ImageVector? = null
