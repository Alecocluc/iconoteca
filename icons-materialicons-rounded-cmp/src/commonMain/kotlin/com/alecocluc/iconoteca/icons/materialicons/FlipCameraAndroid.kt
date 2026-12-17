package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.FlipCameraAndroid: ImageVector
    get() {
        if (_FlipCameraAndroid != null) {
            return _FlipCameraAndroid!!
        }
        _FlipCameraAndroid = ImageVector.Builder(
            name = "FlipCameraAndroid",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 12f)
                curveToRelative(0f, 1.66f, 1.34f, 3f, 3f, 3f)
                reflectiveCurveToRelative(3f, -1.34f, 3f, -3f)
                reflectiveCurveToRelative(-1.34f, -3f, -3f, -3f)
                reflectiveCurveToRelative(-3f, 1.34f, -3f, 3f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 9f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                horizontalLineTo(5.09f)
                curveTo(6.47f, 5.61f, 9.05f, 4f, 12f, 4f)
                curveToRelative(3.49f, 0f, 6.45f, 2.24f, 7.54f, 5.36f)
                curveToRelative(0.14f, 0.39f, 0.53f, 0.64f, 0.94f, 0.64f)
                curveToRelative(0.68f, 0f, 1.18f, -0.67f, 0.96f, -1.31f)
                curveTo(20.07f, 4.79f, 16.36f, 2f, 12f, 2f)
                curveTo(8.73f, 2f, 5.82f, 3.58f, 4f, 6.01f)
                verticalLineTo(5f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                reflectiveCurveToRelative(-1f, 0.45f, -1f, 1f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(4f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                close()
                moveToRelative(8f, 6f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(1.91f)
                curveToRelative(-1.38f, 2.39f, -3.96f, 4f, -6.91f, 4f)
                curveToRelative(-3.49f, 0f, -6.45f, -2.24f, -7.54f, -5.36f)
                arcToRelative(0.998f, 0.998f, 0f, false, false, -0.94f, -0.64f)
                curveToRelative(-0.68f, 0f, -1.18f, 0.67f, -0.96f, 1.31f)
                curveTo(3.93f, 19.21f, 7.64f, 22f, 12f, 22f)
                curveToRelative(3.27f, 0f, 6.18f, -1.58f, 8f, -4.01f)
                verticalLineTo(19f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                reflectiveCurveToRelative(1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-4f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                horizontalLineToRelative(-4f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                close()
            }
        }.build()
        return _FlipCameraAndroid!!
    }

@Suppress("ObjectPropertyName")
private var _FlipCameraAndroid: ImageVector? = null
