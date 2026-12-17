package com.alecocluc.iconoteca.icons.codicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Codicons.Export: ImageVector
    get() {
        if (_Export != null) {
            return _Export!!
        }
        _Export = ImageVector.Builder(
            name = "Export",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.5f, 2.99976f)
                curveTo(1.776f, 2.99976f, 2f, 3.22376f, 2f, 3.49976f)
                verticalLineTo(11.4998f)
                curveTo(2f, 11.7758f, 1.776f, 11.9998f, 1.5f, 11.9998f)
                curveTo(1.224f, 11.9998f, 1f, 11.7758f, 1f, 11.4998f)
                verticalLineTo(3.49976f)
                curveTo(1f, 3.22376f, 1.224f, 2.99976f, 1.5f, 2.99976f)
                close()
                moveTo(10.146f, 3.14576f)
                curveTo(10.341f, 2.95076f, 10.658f, 2.95076f, 10.853f, 3.14576f)
                lineTo(14.853f, 7.14576f)
                curveTo(15.048f, 7.34076f, 15.048f, 7.65776f, 14.853f, 7.85276f)
                lineTo(10.853f, 11.8528f)
                curveTo(10.658f, 12.0478f, 10.341f, 12.0478f, 10.146f, 11.8528f)
                curveTo(9.951f, 11.6578f, 9.951f, 11.3408f, 10.146f, 11.1458f)
                lineTo(13.293f, 7.99976f)
                horizontalLineTo(4.5f)
                curveTo(4.224f, 7.99976f, 4f, 7.77576f, 4f, 7.49976f)
                curveTo(4f, 7.22376f, 4.224f, 6.99976f, 4.5f, 6.99976f)
                horizontalLineTo(13.293f)
                lineTo(10.147f, 3.85376f)
                curveTo(9.952f, 3.65876f, 9.952f, 3.34176f, 10.147f, 3.14676f)
                lineTo(10.146f, 3.14576f)
                close()
            }
        }.build()
        return _Export!!
    }

@Suppress("ObjectPropertyName")
private var _Export: ImageVector? = null
