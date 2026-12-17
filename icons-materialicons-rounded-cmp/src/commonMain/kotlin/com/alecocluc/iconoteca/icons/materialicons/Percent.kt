package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Percent: ImageVector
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
                moveTo(7.5f, 4f)
                curveTo(5.57f, 4f, 4f, 5.57f, 4f, 7.5f)
                reflectiveCurveTo(5.57f, 11f, 7.5f, 11f)
                reflectiveCurveTo(11f, 9.43f, 11f, 7.5f)
                reflectiveCurveTo(9.43f, 4f, 7.5f, 4f)
                close()
                moveToRelative(0f, 5f)
                curveTo(6.67f, 9f, 6f, 8.33f, 6f, 7.5f)
                reflectiveCurveTo(6.67f, 6f, 7.5f, 6f)
                reflectiveCurveTo(9f, 6.67f, 9f, 7.5f)
                reflectiveCurveTo(8.33f, 9f, 7.5f, 9f)
                close()
                moveToRelative(9f, 4f)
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
                moveToRelative(2.79f, -13.29f)
                curveToRelative(0.39f, 0.39f, 0.39f, 1.02f, 0f, 1.41f)
                lineTo(6.12f, 19.29f)
                arcToRelative(0.996f, 0.996f, 0f, true, true, -1.41f, -1.41f)
                lineTo(17.88f, 4.71f)
                arcToRelative(0.996f, 0.996f, 0f, false, true, 1.41f, 0f)
                close()
            }
        }.build()
        return _Percent!!
    }

@Suppress("ObjectPropertyName")
private var _Percent: ImageVector? = null
