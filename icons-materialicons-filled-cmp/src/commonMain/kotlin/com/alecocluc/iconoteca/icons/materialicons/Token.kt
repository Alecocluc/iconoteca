package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.Token: ImageVector
    get() {
        if (_Token != null) {
            return _Token!!
        }
        _Token = ImageVector.Builder(
            name = "Token",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.97f, 6.43f)
                lineTo(12f, 2f)
                lineTo(4.03f, 6.43f)
                lineTo(9.1f, 9.24f)
                curveTo(9.83f, 8.48f, 10.86f, 8f, 12f, 8f)
                reflectiveCurveToRelative(2.17f, 0.48f, 2.9f, 1.24f)
                lineToRelative(5.07f, -2.81f)
                close()
                moveTo(10f, 12f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                reflectiveCurveToRelative(2f, 0.9f, 2f, 2f)
                reflectiveCurveToRelative(-0.9f, 2f, -2f, 2f)
                reflectiveCurveToRelative(-2f, -0.9f, -2f, -2f)
                close()
                moveToRelative(1f, 9.44f)
                lineTo(3f, 17f)
                verticalLineTo(8.14f)
                lineToRelative(5.13f, 2.85f)
                curveToRelative(-0.09f, 0.32f, -0.13f, 0.66f, -0.13f, 1.01f)
                curveToRelative(0f, 1.86f, 1.27f, 3.43f, 3f, 3.87f)
                verticalLineToRelative(5.57f)
                close()
                moveToRelative(2f, 0f)
                verticalLineToRelative(-5.57f)
                curveToRelative(1.73f, -0.44f, 3f, -2.01f, 3f, -3.87f)
                curveToRelative(0f, -0.35f, -0.04f, -0.69f, -0.13f, -1.01f)
                lineTo(21f, 8.14f)
                verticalLineTo(17f)
                lineToRelative(-8f, 4.44f)
                close()
            }
        }.build()
        return _Token!!
    }

@Suppress("ObjectPropertyName")
private var _Token: ImageVector? = null
