package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.LocalFireDepartment: ImageVector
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
                lineToRelative(-2.03f, 2f)
                curveToRelative(-0.46f, 0.46f, -0.82f, 1.03f, -0.93f, 1.67f)
                curveTo(8.74f, 18.41f, 10.18f, 20f, 12f, 20f)
                reflectiveCurveToRelative(3.26f, -1.59f, 2.96f, -3.42f)
                curveToRelative(-0.11f, -0.64f, -0.46f, -1.22f, -0.93f, -1.67f)
                lineTo(12f, 12.9f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.56f, 6.55f)
                curveTo(14.38f, 8.02f, 12f, 7.19f, 12f, 5.3f)
                verticalLineTo(3.77f)
                curveToRelative(0f, -0.8f, -0.89f, -1.28f, -1.55f, -0.84f)
                curveTo(8.12f, 4.49f, 4f, 7.97f, 4f, 13f)
                curveToRelative(0f, 2.92f, 1.56f, 5.47f, 3.89f, 6.86f)
                arcToRelative(4.86f, 4.86f, 0f, false, true, -0.81f, -3.68f)
                curveToRelative(0.19f, -1.04f, 0.75f, -1.98f, 1.51f, -2.72f)
                lineToRelative(2.71f, -2.67f)
                curveToRelative(0.39f, -0.38f, 1.01f, -0.38f, 1.4f, 0f)
                lineToRelative(2.73f, 2.69f)
                curveToRelative(0.74f, 0.73f, 1.3f, 1.65f, 1.48f, 2.68f)
                curveToRelative(0.25f, 1.36f, -0.07f, 2.64f, -0.77f, 3.66f)
                curveToRelative(1.89f, -1.15f, 3.29f, -3.06f, 3.71f, -5.3f)
                curveToRelative(0.61f, -3.27f, -0.81f, -6.37f, -3.22f, -8.1f)
                curveToRelative(-0.33f, -0.25f, -0.8f, -0.2f, -1.07f, 0.13f)
                close()
            }
        }.build()
        return _LocalFireDepartment!!
    }

@Suppress("ObjectPropertyName")
private var _LocalFireDepartment: ImageVector? = null
