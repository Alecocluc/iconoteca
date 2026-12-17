package com.alecocluc.iconoteca.icons.codicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Codicons.ChevronLeft: ImageVector
    get() {
        if (_ChevronLeft != null) {
            return _ChevronLeft!!
        }
        _ChevronLeft = ImageVector.Builder(
            name = "ChevronLeft",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.14601f, 3.14623f)
                lineTo(4.64601f, 7.64623f)
                curveTo(4.45101f, 7.84123f, 4.45101f, 8.15823f, 4.64601f, 8.35323f)
                lineTo(9.14601f, 12.8532f)
                curveTo(9.34101f, 13.0482f, 9.65801f, 13.0482f, 9.85301f, 12.8532f)
                curveTo(10.048f, 12.6582f, 10.048f, 12.3412f, 9.85301f, 12.1462f)
                lineTo(5.70701f, 8.00023f)
                lineTo(9.85301f, 3.85423f)
                curveTo(10.048f, 3.65923f, 10.048f, 3.34223f, 9.85301f, 3.14723f)
                curveTo(9.65801f, 2.95223f, 9.34101f, 2.95223f, 9.14601f, 3.14723f)
                verticalLineTo(3.14623f)
                close()
            }
        }.build()
        return _ChevronLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ChevronLeft: ImageVector? = null
