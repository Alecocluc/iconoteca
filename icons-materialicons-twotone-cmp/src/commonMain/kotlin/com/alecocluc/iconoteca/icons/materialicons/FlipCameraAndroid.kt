package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.FlipCameraAndroid: ImageVector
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
                fillAlpha = 0.3f,
            ) {
                moveTo(11f, 12f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 12f)
                curveToRelative(0f, 1.66f, 1.34f, 3f, 3f, 3f)
                reflectiveCurveToRelative(3f, -1.34f, 3f, -3f)
                reflectiveCurveToRelative(-1.34f, -3f, -3f, -3f)
                reflectiveCurveToRelative(-3f, 1.34f, -3f, 3f)
                close()
                moveToRelative(4f, 0f)
                curveToRelative(0f, 0.55f, -0.45f, 1f, -1f, 1f)
                reflectiveCurveToRelative(-1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                reflectiveCurveToRelative(1f, 0.45f, 1f, 1f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 8f)
                horizontalLineTo(5.09f)
                curveTo(6.47f, 5.61f, 9.05f, 4f, 12f, 4f)
                curveToRelative(3.72f, 0f, 6.85f, 2.56f, 7.74f, 6f)
                horizontalLineToRelative(2.06f)
                curveToRelative(-0.93f, -4.56f, -4.96f, -8f, -9.8f, -8f)
                curveToRelative(-3.27f, 0f, -6.18f, 1.58f, -8f, 4.01f)
                verticalLineTo(4f)
                horizontalLineTo(2f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(6f)
                verticalLineTo(8f)
                close()
                moveToRelative(8f, 6f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2.91f)
                curveToRelative(-1.38f, 2.39f, -3.96f, 4f, -6.91f, 4f)
                curveToRelative(-3.72f, 0f, -6.85f, -2.56f, -7.74f, -6f)
                horizontalLineTo(2.2f)
                curveToRelative(0.93f, 4.56f, 4.96f, 8f, 9.8f, 8f)
                curveToRelative(3.27f, 0f, 6.18f, -1.58f, 8f, -4.01f)
                verticalLineTo(20f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(-6f)
                close()
            }
        }.build()
        return _FlipCameraAndroid!!
    }

@Suppress("ObjectPropertyName")
private var _FlipCameraAndroid: ImageVector? = null
