package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.BedtimeOff: ImageVector
    get() {
        if (_BedtimeOff != null) {
            return _BedtimeOff!!
        }
        _BedtimeOff = ImageVector.Builder(
            name = "BedtimeOff",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.27f, 4.49f)
                curveToRelative(-0.13f, 0.59f, -0.2f, 1.15f, -0.24f, 1.71f)
                lineToRelative(2.05f, 2.05f)
                curveToRelative(-0.27f, -2.05f, 0.1f, -4.22f, 1.26f, -6.23f)
                curveToRelative(-0.12f, 0f, -0.23f, -0.01f, -0.35f, -0.01f)
                arcToRelative(9.9f, 9.9f, 0f, false, false, -5.5f, 1.65f)
                lineToRelative(1.46f, 1.46f)
                curveToRelative(0.42f, -0.24f, 0.86f, -0.46f, 1.32f, -0.63f)
                close()
                moveToRelative(-7.88f, -0.27f)
                lineToRelative(2.27f, 2.27f)
                arcTo(9.934f, 9.934f, 0f, false, false, 2f, 12f)
                curveToRelative(0f, 5.52f, 4.48f, 10f, 10f, 10f)
                curveToRelative(2.04f, 0f, 3.92f, -0.63f, 5.5f, -1.67f)
                lineToRelative(2.28f, 2.28f)
                lineToRelative(1.41f, -1.41f)
                lineTo(2.81f, 2.81f)
                lineTo(1.39f, 4.22f)
                close()
                moveToRelative(3.74f, 3.74f)
                lineToRelative(10.92f, 10.92f)
                curveTo(14.84f, 19.6f, 13.45f, 20f, 12f, 20f)
                curveToRelative(-4.41f, 0f, -8f, -3.59f, -8f, -8f)
                curveToRelative(0f, -1.48f, 0.42f, -2.85f, 1.13f, -4.04f)
                close()
            }
        }.build()
        return _BedtimeOff!!
    }

@Suppress("ObjectPropertyName")
private var _BedtimeOff: ImageVector? = null
