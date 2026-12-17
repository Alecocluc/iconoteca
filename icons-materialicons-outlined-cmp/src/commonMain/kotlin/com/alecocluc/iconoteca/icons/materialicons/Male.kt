package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.Male: ImageVector
    get() {
        if (_Male != null) {
            return _Male!!
        }
        _Male = ImageVector.Builder(
            name = "Male",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.5f, 11f)
                curveToRelative(1.93f, 0f, 3.5f, 1.57f, 3.5f, 3.5f)
                reflectiveCurveTo(11.43f, 18f, 9.5f, 18f)
                reflectiveCurveTo(6f, 16.43f, 6f, 14.5f)
                reflectiveCurveTo(7.57f, 11f, 9.5f, 11f)
                close()
                moveToRelative(0f, -2f)
                curveTo(6.46f, 9f, 4f, 11.46f, 4f, 14.5f)
                reflectiveCurveTo(6.46f, 20f, 9.5f, 20f)
                reflectiveCurveToRelative(5.5f, -2.46f, 5.5f, -5.5f)
                curveToRelative(0f, -1.16f, -0.36f, -2.23f, -0.97f, -3.12f)
                lineTo(18f, 7.42f)
                verticalLineTo(10f)
                horizontalLineToRelative(2f)
                verticalLineTo(4f)
                horizontalLineToRelative(-6f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2.58f)
                lineToRelative(-3.97f, 3.97f)
                curveTo(11.73f, 9.36f, 10.66f, 9f, 9.5f, 9f)
                close()
            }
        }.build()
        return _Male!!
    }

@Suppress("ObjectPropertyName")
private var _Male: ImageVector? = null
