package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.ReplayCircleFilled: ImageVector
    get() {
        if (_ReplayCircleFilled != null) {
            return _ReplayCircleFilled!!
        }
        _ReplayCircleFilled = ImageVector.Builder(
            name = "ReplayCircleFilled",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                curveTo(6.48f, 2f, 2f, 6.48f, 2f, 12f)
                reflectiveCurveToRelative(4.48f, 10f, 10f, 10f)
                reflectiveCurveToRelative(10f, -4.48f, 10f, -10f)
                reflectiveCurveTo(17.52f, 2f, 12f, 2f)
                close()
                moveToRelative(6f, 10.74f)
                curveToRelative(-0.12f, 3.09f, -2.67f, 5.64f, -5.76f, 5.76f)
                arcToRelative(5.995f, 5.995f, 0f, false, true, -6.12f, -4.82f)
                curveToRelative(-0.13f, -0.61f, 0.36f, -1.18f, 0.98f, -1.18f)
                curveToRelative(0.47f, 0f, 0.88f, 0.33f, 0.98f, 0.8f)
                arcToRelative(3.997f, 3.997f, 0f, false, false, 4.72f, 3.12f)
                curveToRelative(1.56f, -0.3f, 2.82f, -1.56f, 3.12f, -3.12f)
                arcTo(4f, 4f, 0f, false, false, 12f, 8.5f)
                verticalLineToRelative(1.79f)
                curveToRelative(0f, 0.45f, -0.54f, 0.67f, -0.85f, 0.35f)
                lineToRelative(-2.8f, -2.79f)
                curveToRelative(-0.2f, -0.2f, -0.2f, -0.51f, 0f, -0.71f)
                lineToRelative(2.79f, -2.79f)
                curveToRelative(0.32f, -0.31f, 0.86f, -0.09f, 0.86f, 0.36f)
                verticalLineTo(6.5f)
                arcToRelative(6.01f, 6.01f, 0f, false, true, 6f, 6.24f)
                close()
            }
        }.build()
        return _ReplayCircleFilled!!
    }

@Suppress("ObjectPropertyName")
private var _ReplayCircleFilled: ImageVector? = null
