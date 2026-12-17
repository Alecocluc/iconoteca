package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.NordicWalking: ImageVector
    get() {
        if (_NordicWalking != null) {
            return _NordicWalking!!
        }
        _NordicWalking = ImageVector.Builder(
            name = "NordicWalking",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.25f, 23f)
                curveToRelative(-0.41f, 0f, -0.75f, -0.34f, -0.75f, -0.75f)
                verticalLineTo(14f)
                horizontalLineTo(19f)
                verticalLineToRelative(8.25f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                close()
                moveTo(4.93f, 23f)
                curveToRelative(0.35f, 0f, 0.66f, -0.24f, 0.73f, -0.59f)
                lineTo(7.53f, 14f)
                horizontalLineTo(6f)
                lineToRelative(-1.8f, 8.09f)
                curveToRelative(-0.1f, 0.47f, 0.25f, 0.91f, 0.73f, 0.91f)
                close()
                moveTo(13.5f, 5.5f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                reflectiveCurveToRelative(-0.9f, -2f, -2f, -2f)
                reflectiveCurveToRelative(-2f, 0.9f, -2f, 2f)
                reflectiveCurveToRelative(0.9f, 2f, 2f, 2f)
                close()
                moveTo(14f, 23f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-5.64f)
                curveToRelative(0f, -0.55f, -0.22f, -1.07f, -0.62f, -1.45f)
                lineTo(12.9f, 13.5f)
                lineToRelative(0.6f, -3f)
                arcToRelative(7.321f, 7.321f, 0f, false, false, 4.36f, 2.41f)
                curveToRelative(0.6f, 0.1f, 1.14f, -0.38f, 1.14f, -0.99f)
                curveToRelative(0f, -0.49f, -0.35f, -0.91f, -0.83f, -0.98f)
                curveToRelative(-1.53f, -0.24f, -2.79f, -1.14f, -3.47f, -2.33f)
                lineToRelative(-1f, -1.6f)
                arcToRelative(2.155f, 2.155f, 0f, false, false, -2.66f, -0.84f)
                lineTo(7.22f, 7.78f)
                curveTo(6.48f, 8.1f, 6f, 8.82f, 6f, 9.62f)
                verticalLineTo(12f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                reflectiveCurveToRelative(1f, -0.45f, 1f, -1f)
                verticalLineTo(9.6f)
                lineToRelative(1.8f, -0.7f)
                lineToRelative(-2.55f, 12.86f)
                curveToRelative(-0.13f, 0.64f, 0.36f, 1.24f, 1.02f, 1.24f)
                curveToRelative(0.49f, 0f, 0.91f, -0.34f, 1.02f, -0.81f)
                lineTo(10.9f, 15f)
                lineToRelative(2.1f, 2f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                close()
            }
        }.build()
        return _NordicWalking!!
    }

@Suppress("ObjectPropertyName")
private var _NordicWalking: ImageVector? = null
