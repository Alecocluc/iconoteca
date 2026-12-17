package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.CompassCalibration: ImageVector
    get() {
        if (_CompassCalibration != null) {
            return _CompassCalibration!!
        }
        _CompassCalibration = ImageVector.Builder(
            name = "CompassCalibration",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 17f)
                arcToRelative(4f, 4f, 0f, true, false, 8f, 0f)
                arcToRelative(4f, 4f, 0f, true, false, -8f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 3f)
                curveTo(8.49f, 3f, 5.28f, 4.29f, 2.8f, 6.41f)
                arcToRelative(1.01f, 1.01f, 0f, false, false, -0.06f, 1.48f)
                lineToRelative(3.6f, 3.6f)
                curveToRelative(0.36f, 0.36f, 0.92f, 0.39f, 1.32f, 0.08f)
                curveToRelative(1.2f, -0.94f, 2.71f, -1.5f, 4.34f, -1.5f)
                curveToRelative(1.64f, 0f, 3.14f, 0.56f, 4.34f, 1.49f)
                curveToRelative(0.4f, 0.31f, 0.96f, 0.28f, 1.31f, -0.08f)
                lineToRelative(3.6f, -3.6f)
                curveToRelative(0.42f, -0.42f, 0.38f, -1.1f, -0.07f, -1.48f)
                curveTo(18.72f, 4.28f, 15.51f, 3f, 12f, 3f)
                close()
            }
        }.build()
        return _CompassCalibration!!
    }

@Suppress("ObjectPropertyName")
private var _CompassCalibration: ImageVector? = null
