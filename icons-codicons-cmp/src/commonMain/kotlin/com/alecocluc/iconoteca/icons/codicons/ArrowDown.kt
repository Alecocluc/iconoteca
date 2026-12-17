package com.alecocluc.iconoteca.icons.codicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Codicons.ArrowDown: ImageVector
    get() {
        if (_ArrowDown != null) {
            return _ArrowDown!!
        }
        _ArrowDown = ImageVector.Builder(
            name = "ArrowDown",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.854f, 8.146f)
                curveTo(13.659f, 7.951f, 13.342f, 7.951f, 13.147f, 8.146f)
                lineTo(9.00096f, 12.292f)
                verticalLineTo(2.5f)
                curveTo(9.00096f, 2.224f, 8.77696f, 2f, 8.50096f, 2f)
                curveTo(8.22496f, 2f, 8.00096f, 2.224f, 8.00096f, 2.5f)
                verticalLineTo(12.293f)
                lineTo(3.85496f, 8.147f)
                curveTo(3.65996f, 7.952f, 3.34296f, 7.952f, 3.14796f, 8.147f)
                curveTo(2.95296f, 8.342f, 2.95296f, 8.659f, 3.14796f, 8.854f)
                lineTo(8.14796f, 13.854f)
                curveTo(8.24596f, 13.952f, 8.37396f, 14f, 8.50196f, 14f)
                curveTo(8.62996f, 14f, 8.75796f, 13.951f, 8.85596f, 13.854f)
                lineTo(13.856f, 8.854f)
                curveTo(14.051f, 8.659f, 14.051f, 8.342f, 13.856f, 8.147f)
                lineTo(13.854f, 8.146f)
                close()
            }
        }.build()
        return _ArrowDown!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowDown: ImageVector? = null
