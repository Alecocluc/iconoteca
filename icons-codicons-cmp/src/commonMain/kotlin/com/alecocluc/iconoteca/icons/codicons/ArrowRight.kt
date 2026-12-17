package com.alecocluc.iconoteca.icons.codicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Codicons.ArrowRight: ImageVector
    get() {
        if (_ArrowRight != null) {
            return _ArrowRight!!
        }
        _ArrowRight = ImageVector.Builder(
            name = "ArrowRight",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.854f, 8.14576f)
                lineTo(8.854f, 3.14576f)
                curveTo(8.659f, 2.95076f, 8.342f, 2.95076f, 8.147f, 3.14576f)
                curveTo(7.952f, 3.34076f, 7.952f, 3.65776f, 8.147f, 3.85276f)
                lineTo(12.293f, 7.99876f)
                horizontalLineTo(2.5f)
                curveTo(2.224f, 7.99876f, 2f, 8.22276f, 2f, 8.49876f)
                curveTo(2f, 8.77476f, 2.224f, 8.99876f, 2.5f, 8.99876f)
                horizontalLineTo(12.293f)
                lineTo(8.147f, 13.1448f)
                curveTo(7.952f, 13.3398f, 7.952f, 13.6568f, 8.147f, 13.8518f)
                curveTo(8.245f, 13.9498f, 8.373f, 13.9978f, 8.501f, 13.9978f)
                curveTo(8.629f, 13.9978f, 8.757f, 13.9488f, 8.855f, 13.8518f)
                lineTo(13.855f, 8.85176f)
                curveTo(14.05f, 8.65676f, 14.05f, 8.33976f, 13.855f, 8.14476f)
                lineTo(13.854f, 8.14576f)
                close()
            }
        }.build()
        return _ArrowRight!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowRight: ImageVector? = null
