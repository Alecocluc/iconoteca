package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.ExpandCircleDown: ImageVector
    get() {
        if (_ExpandCircleDown != null) {
            return _ExpandCircleDown!!
        }
        _ExpandCircleDown = ImageVector.Builder(
            name = "ExpandCircleDown",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                curveTo(6.48f, 2f, 2f, 6.48f, 2f, 12f)
                reflectiveCurveToRelative(4.48f, 10f, 10f, 10f)
                reflectiveCurveToRelative(10f, -4.48f, 10f, -10f)
                reflectiveCurveTo(17.52f, 2f, 12f, 2f)
                close()
                moveToRelative(0f, 13.5f)
                lineTo(7.5f, 11f)
                lineToRelative(1.42f, -1.41f)
                lineTo(12f, 12.67f)
                lineToRelative(3.08f, -3.08f)
                lineTo(16.5f, 11f)
                lineTo(12f, 15.5f)
                close()
            }
        }.build()
        return _ExpandCircleDown!!
    }

@Suppress("ObjectPropertyName")
private var _ExpandCircleDown: ImageVector? = null
