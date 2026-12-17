package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.LocalFireDepartment: ImageVector
    get() {
        if (_LocalFireDepartment != null) {
            return _LocalFireDepartment!!
        }
        _LocalFireDepartment = ImageVector.Builder(
            name = "LocalFireDepartment",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(12f, 12.9f)
                lineToRelative(-2.13f, 2.09f)
                curveToRelative(-0.56f, 0.56f, -0.87f, 1.29f, -0.87f, 2.07f)
                curveTo(9f, 18.68f, 10.35f, 20f, 12f, 20f)
                reflectiveCurveToRelative(3f, -1.32f, 3f, -2.94f)
                curveToRelative(0f, -0.78f, -0.31f, -1.52f, -0.87f, -2.07f)
                lineTo(12f, 12.9f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(16f, 6f)
                lineToRelative(-0.44f, 0.55f)
                curveTo(14.38f, 8.02f, 12f, 7.19f, 12f, 5.3f)
                verticalLineTo(2f)
                reflectiveCurveTo(4f, 6f, 4f, 13f)
                curveToRelative(0f, 2.92f, 1.56f, 5.47f, 3.89f, 6.86f)
                curveToRelative(-0.56f, -0.79f, -0.89f, -1.76f, -0.89f, -2.8f)
                curveToRelative(0f, -1.32f, 0.52f, -2.56f, 1.47f, -3.5f)
                lineTo(12f, 10.1f)
                lineToRelative(3.53f, 3.47f)
                curveToRelative(0.95f, 0.93f, 1.47f, 2.17f, 1.47f, 3.5f)
                curveToRelative(0f, 1.02f, -0.31f, 1.96f, -0.85f, 2.75f)
                curveToRelative(1.89f, -1.15f, 3.29f, -3.06f, 3.71f, -5.3f)
                curveToRelative(0.66f, -3.55f, -1.07f, -6.9f, -3.86f, -8.52f)
                close()
            }
        }.build()
        return _LocalFireDepartment!!
    }

@Suppress("ObjectPropertyName")
private var _LocalFireDepartment: ImageVector? = null
