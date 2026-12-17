package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.HowToReg: ImageVector
    get() {
        if (_HowToReg != null) {
            return _HowToReg!!
        }
        _HowToReg = ImageVector.Builder(
            name = "HowToReg",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(9f, 17f)
                lineToRelative(3f, -2.94f)
                arcToRelative(9.34f, 9.34f, 0f, false, false, -1f, -0.06f)
                curveToRelative(-2.67f, 0f, -8f, 1.34f, -8f, 4f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(9f)
                lineToRelative(-3f, -3f)
                close()
                moveToRelative(2f, -5f)
                curveToRelative(2.21f, 0f, 4f, -1.79f, 4f, -4f)
                reflectiveCurveToRelative(-1.79f, -4f, -4f, -4f)
                reflectiveCurveToRelative(-4f, 1.79f, -4f, 4f)
                reflectiveCurveToRelative(1.79f, 4f, 4f, 4f)
                moveToRelative(4.47f, 8.5f)
                lineTo(12f, 17f)
                lineToRelative(1.4f, -1.41f)
                lineToRelative(2.07f, 2.08f)
                lineToRelative(5.13f, -5.17f)
                lineToRelative(1.4f, 1.41f)
                close()
            }
        }.build()
        return _HowToReg!!
    }

@Suppress("ObjectPropertyName")
private var _HowToReg: ImageVector? = null
