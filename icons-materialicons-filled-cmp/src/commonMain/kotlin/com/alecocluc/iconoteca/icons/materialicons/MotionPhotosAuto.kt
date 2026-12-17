package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.MotionPhotosAuto: ImageVector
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
                moveToRelative(2.88f, 7.88f)
                lineToRelative(1.54f, 1.54f)
                curveTo(4.15f, 10.23f, 4f, 11.1f, 4f, 12f)
                curveToRelative(0f, 4.41f, 3.59f, 8f, 8f, 8f)
                reflectiveCurveToRelative(8f, -3.59f, 8f, -8f)
                reflectiveCurveToRelative(-3.59f, -8f, -8f, -8f)
                curveToRelative(-0.9f, 0f, -1.77f, 0.15f, -2.58f, 0.42f)
                lineTo(7.89f, 2.89f)
                curveTo(9.15f, 2.32f, 10.54f, 2f, 12f, 2f)
                curveToRelative(5.52f, 0f, 10f, 4.48f, 10f, 10f)
                reflectiveCurveToRelative(-4.48f, 10f, -10f, 10f)
                reflectiveCurveTo(2f, 17.52f, 2f, 12f)
                curveToRelative(0f, -1.47f, 0.32f, -2.86f, 0.88f, -4.12f)
                close()
                moveTo(7f, 5.5f)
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
                moveToRelative(-0.71f, -10.5f)
                horizontalLineToRelative(1.43f)
                lineToRelative(3.01f, 8f)
                horizontalLineToRelative(-1.39f)
                lineToRelative(-0.72f, -2.04f)
                horizontalLineToRelative(-3.23f)
                lineToRelative(-0.73f, 2.04f)
                horizontalLineTo(8.28f)
                lineToRelative(3.01f, -8f)
                close()
            }
        }.build()
        return _MotionPhotosAuto!!
    }

@Suppress("ObjectPropertyName")
private var _MotionPhotosAuto: ImageVector? = null
