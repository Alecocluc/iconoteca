package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Cameraswitch: ImageVector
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
                moveToRelative(-4f, 7f)
                curveToRelative(-1.1f, 0f, -2f, -0.9f, -2f, -2f)
                reflectiveCurveToRelative(0.9f, -2f, 2f, -2f)
                reflectiveCurveToRelative(2f, 0.9f, 2f, 2f)
                reflectiveCurveToRelative(-0.9f, 2f, -2f, 2f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.45f, 0.28f)
                curveToRelative(-0.4f, 0.08f, -0.55f, 0.56f, -0.26f, 0.84f)
                lineToRelative(3.01f, 3.01f)
                curveToRelative(0.32f, 0.31f, 0.85f, 0.09f, 0.85f, -0.35f)
                verticalLineTo(2.04f)
                curveToRelative(4.45f, 0.44f, 8.06f, 3.82f, 8.84f, 8.17f)
                curveToRelative(0.08f, 0.46f, 0.5f, 0.78f, 0.97f, 0.78f)
                curveToRelative(0.62f, 0f, 1.09f, -0.57f, 0.98f, -1.18f)
                curveTo(22.61f, 2.89f, 15.79f, -1.12f, 9.45f, 0.28f)
                close()
                moveToRelative(2.35f, 19.59f)
                arcToRelative(0.496f, 0.496f, 0f, false, false, -0.85f, 0.35f)
                verticalLineToRelative(1.74f)
                curveToRelative(-4.45f, -0.44f, -8.06f, -3.82f, -8.84f, -8.17f)
                curveToRelative(-0.08f, -0.46f, -0.5f, -0.78f, -0.97f, -0.78f)
                curveToRelative(-0.62f, 0f, -1.09f, 0.57f, -0.98f, 1.18f)
                curveToRelative(1.24f, 6.92f, 8.06f, 10.93f, 14.4f, 9.53f)
                curveToRelative(0.39f, -0.09f, 0.55f, -0.56f, 0.26f, -0.85f)
                lineToRelative(-3.02f, -3f)
                close()
            }
        }.build()
        return _Cameraswitch!!
    }

@Suppress("ObjectPropertyName")
private var _Cameraswitch: ImageVector? = null
