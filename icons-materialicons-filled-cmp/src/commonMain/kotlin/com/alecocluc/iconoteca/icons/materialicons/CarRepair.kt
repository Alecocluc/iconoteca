package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.CarRepair: ImageVector
    get() {
        if (_CarRepair != null) {
            return _CarRepair!!
        }
        _CarRepair = ImageVector.Builder(
            name = "CarRepair",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.22f, 12f)
                curveToRelative(0.68f, 0f, 1.22f, -0.54f, 1.22f, -1.22f)
                curveToRelative(0f, -0.67f, -0.54f, -1.22f, -1.22f, -1.22f)
                reflectiveCurveTo(15f, 10.11f, 15f, 10.78f)
                curveToRelative(0f, 0.68f, 0.55f, 1.22f, 1.22f, 1.22f)
                close()
                moveToRelative(-9.66f, -1.22f)
                curveToRelative(0f, 0.67f, 0.54f, 1.22f, 1.22f, 1.22f)
                reflectiveCurveTo(9f, 11.46f, 9f, 10.78f)
                curveToRelative(0f, -0.67f, -0.54f, -1.22f, -1.22f, -1.22f)
                reflectiveCurveToRelative(-1.22f, 0.55f, -1.22f, 1.22f)
                close()
                moveTo(7.61f, 4f)
                lineTo(6.28f, 8f)
                horizontalLineToRelative(11.43f)
                lineToRelative(-1.33f, -4f)
                horizontalLineTo(7.61f)
                close()
                moveToRelative(8.67f, -1f)
                reflectiveCurveToRelative(0.54f, 0.01f, 0.92f, 0.54f)
                curveToRelative(0.02f, 0.02f, 0.03f, 0.04f, 0.05f, 0.07f)
                curveToRelative(0.07f, 0.11f, 0.14f, 0.24f, 0.19f, 0.4f)
                curveToRelative(0.22f, 0.65f, 1.56f, 4.68f, 1.56f, 4.68f)
                verticalLineToRelative(6.5f)
                curveToRelative(0f, 0.45f, -0.35f, 0.81f, -0.78f, 0.81f)
                horizontalLineToRelative(-0.44f)
                curveToRelative(-0.43f, 0f, -0.78f, -0.36f, -0.78f, -0.81f)
                verticalLineTo(14f)
                horizontalLineTo(7f)
                verticalLineToRelative(1.19f)
                curveToRelative(0f, 0.45f, -0.35f, 0.81f, -0.78f, 0.81f)
                horizontalLineToRelative(-0.44f)
                curveToRelative(-0.43f, 0f, -0.78f, -0.36f, -0.78f, -0.81f)
                verticalLineToRelative(-6.5f)
                reflectiveCurveTo(6.34f, 4.67f, 6.55f, 4f)
                curveToRelative(0.05f, -0.16f, 0.12f, -0.28f, 0.19f, -0.4f)
                curveToRelative(0.03f, -0.02f, 0.04f, -0.04f, 0.06f, -0.06f)
                curveToRelative(0.38f, -0.53f, 0.92f, -0.54f, 0.92f, -0.54f)
                horizontalLineToRelative(8.56f)
                close()
                moveTo(4f, 17.01f)
                horizontalLineToRelative(16f)
                verticalLineTo(19f)
                horizontalLineToRelative(-7f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-3f)
                horizontalLineTo(4f)
                verticalLineToRelative(-1.99f)
                close()
            }
        }.build()
        return _CarRepair!!
    }

@Suppress("ObjectPropertyName")
private var _CarRepair: ImageVector? = null
