package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.NoCrash: ImageVector
    get() {
        if (_NoCrash != null) {
            return _NoCrash!!
        }
        _NoCrash = ImageVector.Builder(
            name = "NoCrash",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.57f, 8f)
                horizontalLineTo(5.43f)
                lineTo(3f, 15f)
                verticalLineToRelative(9f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(-9f)
                lineToRelative(-2.43f, -7f)
                close()
                moveTo(6.85f, 10f)
                horizontalLineToRelative(10.29f)
                lineToRelative(1.04f, 3f)
                horizontalLineTo(5.81f)
                lineToRelative(1.04f, -3f)
                close()
                moveTo(6f, 17.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                reflectiveCurveToRelative(1.5f, 0.67f, 1.5f, 1.5f)
                reflectiveCurveTo(8.33f, 19f, 7.5f, 19f)
                reflectiveCurveTo(6f, 18.33f, 6f, 17.5f)
                close()
                moveToRelative(9f, 0f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                reflectiveCurveToRelative(1.5f, 0.67f, 1.5f, 1.5f)
                reflectiveCurveToRelative(-0.67f, 1.5f, -1.5f, 1.5f)
                reflectiveCurveToRelative(-1.5f, -0.67f, -1.5f, -1.5f)
                close()
                moveTo(12f, 6.36f)
                lineTo(9.17f, 3.54f)
                lineToRelative(1.41f, -1.41f)
                lineTo(12f, 3.54f)
                lineTo(15.54f, 0f)
                lineToRelative(1.41f, 1.41f)
                lineTo(12f, 6.36f)
                close()
            }
        }.build()
        return _NoCrash!!
    }

@Suppress("ObjectPropertyName")
private var _NoCrash: ImageVector? = null
