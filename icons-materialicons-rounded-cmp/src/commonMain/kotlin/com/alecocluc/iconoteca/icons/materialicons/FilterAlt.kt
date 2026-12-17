package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.FilterAlt: ImageVector
    get() {
        if (_FilterAlt != null) {
            return _FilterAlt!!
        }
        _FilterAlt = ImageVector.Builder(
            name = "FilterAlt",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.25f, 5.61f)
                curveTo(6.57f, 8.59f, 10f, 13f, 10f, 13f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                reflectiveCurveToRelative(2f, -0.9f, 2f, -2f)
                verticalLineToRelative(-5f)
                reflectiveCurveToRelative(3.43f, -4.41f, 5.75f, -7.39f)
                curveToRelative(0.51f, -0.66f, 0.04f, -1.61f, -0.8f, -1.61f)
                horizontalLineTo(5.04f)
                curveToRelative(-0.83f, 0f, -1.3f, 0.95f, -0.79f, 1.61f)
                close()
            }
        }.build()
        return _FilterAlt!!
    }

@Suppress("ObjectPropertyName")
private var _FilterAlt: ImageVector? = null
