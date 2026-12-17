package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.BedtimeOff: ImageVector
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
                moveTo(11.65f, 3.46f)
                curveToRelative(0.27f, -0.71f, -0.36f, -1.45f, -1.12f, -1.34f)
                curveToRelative(-1.48f, 0.21f, -2.85f, 0.76f, -4.04f, 1.54f)
                lineToRelative(4.59f, 4.59f)
                curveToRelative(-0.2f, -1.56f, -0.04f, -3.2f, 0.57f, -4.79f)
                close()
                moveToRelative(-9.55f, 0.05f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, 1.41f)
                lineToRelative(1.56f, 1.56f)
                curveToRelative(-1.4f, 2.11f, -2.02f, 4.77f, -1.46f, 7.56f)
                curveToRelative(0.79f, 3.94f, 3.99f, 7.07f, 7.94f, 7.78f)
                curveToRelative(2.74f, 0.49f, 5.3f, -0.15f, 7.35f, -1.51f)
                lineToRelative(1.57f, 1.57f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, -1.41f)
                lineTo(3.51f, 3.51f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, -1.41f, 0f)
                close()
            }
        }.build()
        return _BedtimeOff!!
    }

@Suppress("ObjectPropertyName")
private var _BedtimeOff: ImageVector? = null
