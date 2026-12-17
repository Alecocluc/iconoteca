package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.HowToReg: ImageVector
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
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(12f, 20f)
                lineToRelative(-0.86f, -0.86f)
                arcToRelative(2.997f, 2.997f, 0f, false, true, 0.02f, -4.26f)
                lineToRelative(0.84f, -0.82f)
                arcToRelative(9.34f, 9.34f, 0f, false, false, -1f, -0.06f)
                curveToRelative(-2.67f, 0f, -8f, 1.34f, -8f, 4f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(9f)
                close()
                moveToRelative(-1f, -8f)
                curveToRelative(2.21f, 0f, 4f, -1.79f, 4f, -4f)
                reflectiveCurveToRelative(-1.79f, -4f, -4f, -4f)
                reflectiveCurveToRelative(-4f, 1.79f, -4f, 4f)
                reflectiveCurveToRelative(1.79f, 4f, 4f, 4f)
                moveToRelative(5.18f, 7.78f)
                curveToRelative(-0.39f, 0.39f, -1.03f, 0.39f, -1.42f, 0f)
                lineToRelative(-2.07f, -2.09f)
                arcToRelative(0.99f, 0.99f, 0f, false, true, 0f, -1.39f)
                lineToRelative(0.01f, -0.01f)
                arcToRelative(0.984f, 0.984f, 0f, false, true, 1.4f, 0f)
                lineToRelative(1.37f, 1.37f)
                lineToRelative(4.43f, -4.46f)
                arcToRelative(0.996f, 0.996f, 0f, false, true, 1.41f, 0f)
                lineToRelative(0.01f, 0.01f)
                arcToRelative(0.99f, 0.99f, 0f, false, true, 0f, 1.39f)
                lineToRelative(-5.14f, 5.18f)
                close()
            }
        }.build()
        return _HowToReg!!
    }

@Suppress("ObjectPropertyName")
private var _HowToReg: ImageVector? = null
