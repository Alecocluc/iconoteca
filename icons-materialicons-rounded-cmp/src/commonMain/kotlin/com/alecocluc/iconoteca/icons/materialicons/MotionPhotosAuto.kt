package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.MotionPhotosAuto: ImageVector
    get() {
        if (_MotionPhotosAuto != null) {
            return _MotionPhotosAuto!!
        }
        _MotionPhotosAuto = ImageVector.Builder(
            name = "MotionPhotosAuto",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 9f)
                curveToRelative(0.26f, 0.26f, 0.34f, 0.63f, 0.25f, 0.98f)
                arcToRelative(8.08f, 8.08f, 0f, false, false, 0.1f, 4.38f)
                curveToRelative(0.88f, 2.91f, 3.44f, 5.1f, 6.44f, 5.55f)
                curveToRelative(5.52f, 0.81f, 10.19f, -4.06f, 9.03f, -9.62f)
                curveToRelative(-0.65f, -3.13f, -3.23f, -5.61f, -6.37f, -6.16f)
                arcToRelative(8.169f, 8.169f, 0f, false, false, -3.46f, 0.13f)
                curveToRelative(-0.35f, 0.09f, -0.73f, 0f, -0.98f, -0.25f)
                curveToRelative(-0.56f, -0.56f, -0.28f, -1.49f, 0.47f, -1.69f)
                curveToRelative(1.47f, -0.38f, 3.06f, -0.44f, 4.7f, -0.09f)
                curveToRelative(3.98f, 0.86f, 7.09f, 4.18f, 7.7f, 8.2f)
                curveToRelative(1.04f, 6.81f, -4.82f, 12.58f, -11.64f, 11.42f)
                curveToRelative(-4.01f, -0.69f, -7.26f, -3.86f, -8.04f, -7.85f)
                curveToRelative(-0.31f, -1.59f, -0.24f, -3.12f, 0.12f, -4.53f)
                curveTo(2.52f, 8.72f, 3.45f, 8.45f, 4f, 9f)
                close()
                moveToRelative(3f, -3.5f)
                curveTo(7f, 6.33f, 6.33f, 7f, 5.5f, 7f)
                reflectiveCurveTo(4f, 6.33f, 4f, 5.5f)
                reflectiveCurveTo(4.67f, 4f, 5.5f, 4f)
                reflectiveCurveTo(7f, 4.67f, 7f, 5.5f)
                close()
                moveToRelative(5.03f, 3.49f)
                horizontalLineToRelative(-0.07f)
                lineTo(10.8f, 12.3f)
                horizontalLineToRelative(2.39f)
                lineToRelative(-1.16f, -3.31f)
                close()
                moveTo(12f, 18f)
                curveToRelative(3.31f, 0f, 6f, -2.69f, 6f, -6f)
                reflectiveCurveToRelative(-2.69f, -6f, -6f, -6f)
                reflectiveCurveToRelative(-6f, 2.69f, -6f, 6f)
                reflectiveCurveToRelative(2.69f, 6f, 6f, 6f)
                close()
                moveToRelative(-3.39f, -3.37f)
                lineToRelative(2.43f, -6.46f)
                curveToRelative(0.15f, -0.4f, 0.53f, -0.67f, 0.96f, -0.67f)
                reflectiveCurveToRelative(0.82f, 0.27f, 0.97f, 0.67f)
                lineToRelative(2.43f, 6.46f)
                curveToRelative(0.16f, 0.42f, -0.15f, 0.87f, -0.6f, 0.87f)
                curveToRelative(-0.27f, 0f, -0.52f, -0.17f, -0.61f, -0.43f)
                lineToRelative(-0.56f, -1.61f)
                horizontalLineTo(10.4f)
                lineToRelative(-0.57f, 1.62f)
                curveToRelative(-0.09f, 0.26f, -0.33f, 0.43f, -0.61f, 0.43f)
                arcToRelative(0.654f, 0.654f, 0f, false, true, -0.61f, -0.88f)
                close()
            }
        }.build()
        return _MotionPhotosAuto!!
    }

@Suppress("ObjectPropertyName")
private var _MotionPhotosAuto: ImageVector? = null
