package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Elementor: ImageVector
    get() {
        if (_Elementor != null) {
            return _Elementor!!
        }
        _Elementor = ImageVector.Builder(
            name = "Elementor",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                curveTo(5.372f, 0f, 0f, 5.372f, 0f, 12f)
                curveToRelative(0f, 6.626f, 5.372f, 12f, 12f, 12f)
                reflectiveCurveToRelative(12f, -5.372f, 12f, -12f)
                curveToRelative(0f, -6.626f, -5.372f, -12f, -12f, -12f)
                close()
                moveTo(9f, 17f)
                horizontalLineTo(7f)
                verticalLineTo(7f)
                horizontalLineTo(9f)
                close()
                moveToRelative(8f, 0f)
                horizontalLineTo(11f)
                verticalLineTo(15f)
                horizontalLineToRelative(6f)
                close()
                moveToRelative(0f, -4f)
                horizontalLineTo(11f)
                verticalLineTo(11f)
                horizontalLineToRelative(6f)
                close()
                moveToRelative(0f, -4f)
                horizontalLineTo(11f)
                verticalLineTo(7f)
                horizontalLineToRelative(6f)
                close()
            }
        }.build()
        return _Elementor!!
    }

@Suppress("ObjectPropertyName")
private var _Elementor: ImageVector? = null
