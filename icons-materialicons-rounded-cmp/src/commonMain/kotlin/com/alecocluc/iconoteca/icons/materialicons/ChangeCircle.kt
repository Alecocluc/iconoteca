package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.ChangeCircle: ImageVector
    get() {
        if (_ChangeCircle != null) {
            return _ChangeCircle!!
        }
        _ChangeCircle = ImageVector.Builder(
            name = "ChangeCircle",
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
                moveToRelative(0.91f, 16.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.85f, -0.35f)
                verticalLineTo(17f)
                horizontalLineTo(12f)
                curveToRelative(-1.28f, 0f, -2.56f, -0.49f, -3.54f, -1.46f)
                arcToRelative(5.005f, 5.005f, 0f, false, true, -1.14f, -5.3f)
                curveToRelative(0.19f, -0.51f, 0.86f, -0.64f, 1.24f, -0.25f)
                curveToRelative(0.22f, 0.22f, 0.27f, 0.54f, 0.17f, 0.82f)
                curveToRelative(-0.46f, 1.24f, -0.2f, 2.68f, 0.8f, 3.68f)
                curveToRelative(0.7f, 0.7f, 1.62f, 1.03f, 2.54f, 1.01f)
                verticalLineToRelative(-0.94f)
                curveToRelative(0f, -0.45f, 0.54f, -0.67f, 0.85f, -0.35f)
                lineToRelative(1.62f, 1.62f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.51f, 0f, 0.71f)
                lineToRelative(-1.63f, 1.61f)
                close()
                moveToRelative(2.53f, -4.13f)
                arcToRelative(0.78f, 0.78f, 0f, false, true, -0.17f, -0.82f)
                curveToRelative(0.46f, -1.24f, 0.2f, -2.68f, -0.8f, -3.68f)
                curveToRelative(-0.7f, -0.7f, -1.62f, -1.04f, -2.53f, -1.02f)
                verticalLineToRelative(0.94f)
                curveToRelative(0f, 0.45f, -0.54f, 0.67f, -0.85f, 0.35f)
                lineTo(9.46f, 8.18f)
                curveToRelative(-0.2f, -0.2f, -0.2f, -0.51f, 0f, -0.71f)
                lineToRelative(1.62f, -1.62f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.85f, 0.35f)
                verticalLineToRelative(0.81f)
                curveToRelative(1.3f, -0.02f, 2.61f, 0.45f, 3.6f, 1.45f)
                arcToRelative(5.005f, 5.005f, 0f, false, true, 1.14f, 5.3f)
                curveToRelative(-0.19f, 0.52f, -0.85f, 0.65f, -1.23f, 0.26f)
                close()
            }
        }.build()
        return _ChangeCircle!!
    }

@Suppress("ObjectPropertyName")
private var _ChangeCircle: ImageVector? = null
