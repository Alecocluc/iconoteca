package com.alecocluc.iconoteca.icons.codicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Codicons.LinkExternal: ImageVector
    get() {
        if (_LinkExternal != null) {
            return _LinkExternal!!
        }
        _LinkExternal = ImageVector.Builder(
            name = "LinkExternal",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 9.5f)
                verticalLineTo(12.5f)
                curveTo(15f, 13.879f, 13.879f, 15f, 12.5f, 15f)
                horizontalLineTo(3.5f)
                curveTo(2.121f, 15f, 1f, 13.879f, 1f, 12.5f)
                verticalLineTo(3.5f)
                curveTo(1f, 2.121f, 2.121f, 1f, 3.5f, 1f)
                horizontalLineTo(6.5f)
                curveTo(6.776f, 1f, 7f, 1.224f, 7f, 1.5f)
                curveTo(7f, 1.776f, 6.776f, 2f, 6.5f, 2f)
                horizontalLineTo(3.5f)
                curveTo(2.673f, 2f, 2f, 2.673f, 2f, 3.5f)
                verticalLineTo(12.5f)
                curveTo(2f, 13.327f, 2.673f, 14f, 3.5f, 14f)
                horizontalLineTo(12.5f)
                curveTo(13.327f, 14f, 14f, 13.327f, 14f, 12.5f)
                verticalLineTo(9.5f)
                curveTo(14f, 9.224f, 14.224f, 9f, 14.5f, 9f)
                curveTo(14.776f, 9f, 15f, 9.224f, 15f, 9.5f)
                close()
                moveTo(14.5f, 1f)
                horizontalLineTo(9.5f)
                curveTo(9.224f, 1f, 9f, 1.224f, 9f, 1.5f)
                curveTo(9f, 1.776f, 9.224f, 2f, 9.5f, 2f)
                horizontalLineTo(13.293f)
                lineTo(9.147f, 6.146f)
                curveTo(8.952f, 6.341f, 8.952f, 6.658f, 9.147f, 6.853f)
                curveTo(9.245f, 6.951f, 9.373f, 6.999f, 9.501f, 6.999f)
                curveTo(9.629f, 6.999f, 9.757f, 6.95f, 9.855f, 6.853f)
                lineTo(14.001f, 2.707f)
                verticalLineTo(6.5f)
                curveTo(14.001f, 6.776f, 14.225f, 7f, 14.501f, 7f)
                curveTo(14.777f, 7f, 15.001f, 6.776f, 15.001f, 6.5f)
                verticalLineTo(1.5f)
                curveTo(15.001f, 1.224f, 14.777f, 1f, 14.501f, 1f)
                horizontalLineTo(14.5f)
                close()
            }
        }.build()
        return _LinkExternal!!
    }

@Suppress("ObjectPropertyName")
private var _LinkExternal: ImageVector? = null
