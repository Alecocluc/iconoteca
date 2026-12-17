package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Cameraswitch: ImageVector
    get() {
        if (_Cameraswitch != null) {
            return _Cameraswitch!!
        }
        _Cameraswitch = ImageVector.Builder(
            name = "Cameraswitch",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(13.17f, 8f)
                horizontalLineToRelative(-2.34f)
                lineToRelative(-1f, 1f)
                horizontalLineTo(8f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(8f)
                verticalLineTo(9f)
                horizontalLineToRelative(-1.83f)
                lineToRelative(-1f, -1f)
                close()
                moveTo(12f, 14f)
                curveToRelative(-1.1f, 0f, -2f, -0.9f, -2f, -2f)
                reflectiveCurveToRelative(0.9f, -2f, 2f, -2f)
                reflectiveCurveToRelative(2f, 0.9f, 2f, 2f)
                reflectiveCurveToRelative(-0.9f, 2f, -2f, 2f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 7f)
                horizontalLineToRelative(-1f)
                lineToRelative(-1f, -1f)
                horizontalLineToRelative(-4f)
                lineTo(9f, 7f)
                horizontalLineTo(8f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(8f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(9f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(0f, 8f)
                horizontalLineTo(8f)
                verticalLineTo(9f)
                horizontalLineToRelative(1.83f)
                lineToRelative(1f, -1f)
                horizontalLineToRelative(2.34f)
                lineToRelative(1f, 1f)
                horizontalLineTo(16f)
                verticalLineToRelative(6f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 12f)
                arcToRelative(2f, 2f, 0f, true, false, 4f, 0f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.57f, 0.52f)
                lineTo(13.05f, 5f)
                verticalLineTo(2.05f)
                curveToRelative(4.72f, 0.47f, 8.48f, 4.23f, 8.95f, 8.95f)
                horizontalLineToRelative(2f)
                curveTo(23.34f, 3.03f, 15.49f, -1.58f, 8.57f, 0.52f)
                close()
                moveToRelative(2.38f, 21.44f)
                curveToRelative(-4.72f, -0.47f, -8.48f, -4.23f, -8.95f, -8.95f)
                horizontalLineTo(0f)
                curveToRelative(0.66f, 7.97f, 8.51f, 12.58f, 15.43f, 10.48f)
                lineToRelative(-4.48f, -4.48f)
                verticalLineToRelative(2.95f)
                close()
            }
        }.build()
        return _Cameraswitch!!
    }

@Suppress("ObjectPropertyName")
private var _Cameraswitch: ImageVector? = null
