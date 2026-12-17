package com.alecocluc.iconoteca.icons.codicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Codicons.ArrowLeft: ImageVector
    get() {
        if (_ArrowLeft != null) {
            return _ArrowLeft!!
        }
        _ArrowLeft = ImageVector.Builder(
            name = "ArrowLeft",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.5f, 8.00023f)
                horizontalLineTo(3.70701f)
                lineTo(7.85301f, 3.85423f)
                curveTo(8.04801f, 3.65923f, 8.04801f, 3.34223f, 7.85301f, 3.14723f)
                curveTo(7.65801f, 2.95223f, 7.34101f, 2.95223f, 7.14601f, 3.14723f)
                lineTo(2.14601f, 8.14723f)
                curveTo(1.95101f, 8.34223f, 1.95101f, 8.65923f, 2.14601f, 8.85423f)
                lineTo(7.14601f, 13.8542f)
                curveTo(7.24401f, 13.9522f, 7.37201f, 14.0002f, 7.50001f, 14.0002f)
                curveTo(7.62801f, 14.0002f, 7.75601f, 13.9512f, 7.85401f, 13.8542f)
                curveTo(8.04901f, 13.6592f, 8.04901f, 13.3422f, 7.85401f, 13.1472f)
                lineTo(3.70801f, 9.00123f)
                horizontalLineTo(13.501f)
                curveTo(13.777f, 9.00123f, 14.001f, 8.77723f, 14.001f, 8.50123f)
                curveTo(14.001f, 8.22523f, 13.777f, 8.00123f, 13.501f, 8.00123f)
                lineTo(13.5f, 8.00023f)
                close()
            }
        }.build()
        return _ArrowLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowLeft: ImageVector? = null
