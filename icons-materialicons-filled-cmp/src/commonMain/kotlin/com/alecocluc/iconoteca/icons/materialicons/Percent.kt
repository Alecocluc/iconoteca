package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.Percent: ImageVector
    get() {
        if (_Percent != null) {
            return _Percent!!
        }
        _Percent = ImageVector.Builder(
            name = "Percent",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.5f, 11f)
                curveTo(9.43f, 11f, 11f, 9.43f, 11f, 7.5f)
                reflectiveCurveTo(9.43f, 4f, 7.5f, 4f)
                reflectiveCurveTo(4f, 5.57f, 4f, 7.5f)
                reflectiveCurveTo(5.57f, 11f, 7.5f, 11f)
                close()
                moveToRelative(0f, -5f)
                curveTo(8.33f, 6f, 9f, 6.67f, 9f, 7.5f)
                reflectiveCurveTo(8.33f, 9f, 7.5f, 9f)
                reflectiveCurveTo(6f, 8.33f, 6f, 7.5f)
                reflectiveCurveTo(6.67f, 6f, 7.5f, 6f)
                close()
                moveTo(4.002f, 18.583f)
                lineTo(18.59f, 3.996f)
                lineToRelative(1.414f, 1.414f)
                lineTo(5.417f, 19.997f)
                close()
                moveTo(16.5f, 13f)
                curveToRelative(-1.93f, 0f, -3.5f, 1.57f, -3.5f, 3.5f)
                reflectiveCurveToRelative(1.57f, 3.5f, 3.5f, 3.5f)
                reflectiveCurveToRelative(3.5f, -1.57f, 3.5f, -3.5f)
                reflectiveCurveToRelative(-1.57f, -3.5f, -3.5f, -3.5f)
                close()
                moveToRelative(0f, 5f)
                curveToRelative(-0.83f, 0f, -1.5f, -0.67f, -1.5f, -1.5f)
                reflectiveCurveToRelative(0.67f, -1.5f, 1.5f, -1.5f)
                reflectiveCurveToRelative(1.5f, 0.67f, 1.5f, 1.5f)
                reflectiveCurveToRelative(-0.67f, 1.5f, -1.5f, 1.5f)
                close()
            }
        }.build()
        return _Percent!!
    }

@Suppress("ObjectPropertyName")
private var _Percent: ImageVector? = null
