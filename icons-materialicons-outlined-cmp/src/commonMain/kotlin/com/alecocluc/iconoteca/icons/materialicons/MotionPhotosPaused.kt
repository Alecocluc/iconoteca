package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.MotionPhotosPaused: ImageVector
    get() {
        if (_MotionPhotosPaused != null) {
            return _MotionPhotosPaused!!
        }
        _MotionPhotosPaused = ImageVector.Builder(
            name = "MotionPhotosPaused",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 12f)
                curveToRelative(0f, 5.52f, -4.48f, 10f, -10f, 10f)
                reflectiveCurveTo(2f, 17.52f, 2f, 12f)
                curveToRelative(0f, -1.19f, 0.22f, -2.32f, 0.6f, -3.38f)
                lineToRelative(1.88f, 0.68f)
                curveTo(4.17f, 10.14f, 4f, 11.05f, 4f, 12f)
                curveToRelative(0f, 4.41f, 3.59f, 8f, 8f, 8f)
                reflectiveCurveToRelative(8f, -3.59f, 8f, -8f)
                reflectiveCurveToRelative(-3.59f, -8f, -8f, -8f)
                curveToRelative(-0.95f, 0f, -1.85f, 0.17f, -2.69f, 0.48f)
                lineToRelative(-0.68f, -1.89f)
                curveTo(9.69f, 2.22f, 10.82f, 2f, 12f, 2f)
                curveToRelative(5.52f, 0f, 10f, 4.48f, 10f, 10f)
                close()
                moveTo(5.5f, 4f)
                curveTo(4.67f, 4f, 4f, 4.67f, 4f, 5.5f)
                reflectiveCurveTo(4.67f, 7f, 5.5f, 7f)
                reflectiveCurveTo(7f, 6.33f, 7f, 5.5f)
                reflectiveCurveTo(6.33f, 4f, 5.5f, 4f)
                close()
                moveTo(11f, 16f)
                verticalLineTo(8f)
                horizontalLineTo(9f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(2f)
                close()
                moveToRelative(4f, 0f)
                verticalLineTo(8f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(2f)
                close()
            }
        }.build()
        return _MotionPhotosPaused!!
    }

@Suppress("ObjectPropertyName")
private var _MotionPhotosPaused: ImageVector? = null
