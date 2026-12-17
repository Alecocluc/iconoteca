package com.alecocluc.iconoteca.icons.codicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Codicons.OpenInProduct: ImageVector
    get() {
        if (_OpenInProduct != null) {
            return _OpenInProduct!!
        }
        _OpenInProduct = ImageVector.Builder(
            name = "OpenInProduct",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 3.5f)
                verticalLineTo(6.5f)
                curveTo(15f, 6.776f, 14.776f, 7f, 14.5f, 7f)
                curveTo(14.224f, 7f, 14f, 6.776f, 14f, 6.5f)
                verticalLineTo(3.5f)
                curveTo(14f, 2.673f, 13.327f, 2f, 12.5f, 2f)
                horizontalLineTo(3.5f)
                curveTo(2.673f, 2f, 2f, 2.673f, 2f, 3.5f)
                verticalLineTo(12.5f)
                curveTo(2f, 13.327f, 2.673f, 14f, 3.5f, 14f)
                horizontalLineTo(6.5f)
                curveTo(6.776f, 14f, 7f, 14.224f, 7f, 14.5f)
                curveTo(7f, 14.776f, 6.776f, 15f, 6.5f, 15f)
                horizontalLineTo(3.5f)
                curveTo(2.121f, 15f, 1f, 13.879f, 1f, 12.5f)
                verticalLineTo(3.5f)
                curveTo(1f, 2.121f, 2.121f, 1f, 3.5f, 1f)
                horizontalLineTo(12.5f)
                curveTo(13.879f, 1f, 15f, 2.121f, 15f, 3.5f)
                close()
                moveTo(15f, 9.5f)
                curveTo(15f, 9.224f, 14.776f, 9f, 14.5f, 9f)
                horizontalLineTo(9.5f)
                curveTo(9.224f, 9f, 9f, 9.224f, 9f, 9.5f)
                verticalLineTo(14.5f)
                curveTo(9f, 14.776f, 9.224f, 15f, 9.5f, 15f)
                curveTo(9.776f, 15f, 10f, 14.776f, 10f, 14.5f)
                verticalLineTo(10.707f)
                lineTo(14.146f, 14.853f)
                curveTo(14.244f, 14.951f, 14.372f, 14.999f, 14.5f, 14.999f)
                curveTo(14.628f, 14.999f, 14.756f, 14.95f, 14.854f, 14.853f)
                curveTo(15.049f, 14.658f, 15.049f, 14.341f, 14.854f, 14.146f)
                lineTo(10.708f, 10f)
                horizontalLineTo(14.501f)
                curveTo(14.777f, 10f, 15.001f, 9.776f, 15.001f, 9.5f)
                horizontalLineTo(15f)
                close()
            }
        }.build()
        return _OpenInProduct!!
    }

@Suppress("ObjectPropertyName")
private var _OpenInProduct: ImageVector? = null
