package com.alecocluc.iconoteca.icons.codicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Codicons.Download: ImageVector
    get() {
        if (_Download != null) {
            return _Download!!
        }
        _Download = ImageVector.Builder(
            name = "Download",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 13.5f)
                curveTo(12f, 13.776f, 11.776f, 14f, 11.5f, 14f)
                horizontalLineTo(3.5f)
                curveTo(3.224f, 14f, 3f, 13.776f, 3f, 13.5f)
                curveTo(3f, 13.224f, 3.224f, 13f, 3.5f, 13f)
                horizontalLineTo(11.5f)
                curveTo(11.776f, 13f, 12f, 13.224f, 12f, 13.5f)
                close()
                moveTo(7.146f, 11.854f)
                curveTo(7.341f, 12.049f, 7.658f, 12.049f, 7.853f, 11.854f)
                lineTo(11.853f, 7.854f)
                curveTo(12.048f, 7.659f, 12.048f, 7.342f, 11.853f, 7.147f)
                curveTo(11.658f, 6.952f, 11.341f, 6.952f, 11.146f, 7.147f)
                lineTo(8f, 10.294f)
                verticalLineTo(1.5f)
                curveTo(8f, 1.224f, 7.776f, 1f, 7.5f, 1f)
                curveTo(7.224f, 1f, 7f, 1.224f, 7f, 1.5f)
                verticalLineTo(10.293f)
                lineTo(3.854f, 7.146f)
                curveTo(3.659f, 6.951f, 3.342f, 6.951f, 3.147f, 7.146f)
                curveTo(2.952f, 7.341f, 2.952f, 7.658f, 3.147f, 7.853f)
                lineTo(7.147f, 11.853f)
                lineTo(7.146f, 11.854f)
                close()
            }
        }.build()
        return _Download!!
    }

@Suppress("ObjectPropertyName")
private var _Download: ImageVector? = null
