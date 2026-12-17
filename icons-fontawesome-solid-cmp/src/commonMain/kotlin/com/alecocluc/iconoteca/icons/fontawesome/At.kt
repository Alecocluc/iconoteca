package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.At: ImageVector
    get() {
        if (_At != null) {
            return _At!!
        }
        _At = ImageVector.Builder(
            name = "At",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(256f, 64f)
                curveTo(150f, 64f, 64f, 150f, 64f, 256f)
                reflectiveCurveToRelative(86f, 192f, 192f, 192f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                curveTo(114.6f, 512f, 0f, 397.4f, 0f, 256f)
                reflectiveCurveTo(114.6f, 0f, 256f, 0f)
                reflectiveCurveTo(512f, 114.6f, 512f, 256f)
                lineToRelative(0f, 32f)
                curveToRelative(0f, 53f, -43f, 96f, -96f, 96f)
                curveToRelative(-29.3f, 0f, -55.6f, -13.2f, -73.2f, -33.9f)
                curveToRelative(-22.8f, 21f, -53.3f, 33.9f, -86.8f, 33.9f)
                curveToRelative(-70.7f, 0f, -128f, -57.3f, -128f, -128f)
                reflectiveCurveToRelative(57.3f, -128f, 128f, -128f)
                curveToRelative(27.9f, 0f, 53.7f, 8.9f, 74.7f, 24.1f)
                curveToRelative(5.7f, -5f, 13.1f, -8.1f, 21.3f, -8.1f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                lineToRelative(0f, 112f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -32f)
                curveToRelative(0f, -106f, -86f, -192f, -192f, -192f)
                close()
                moveToRelative(64f, 192f)
                arcToRelative(64f, 64f, 0f, true, false, -128f, 0f)
                arcToRelative(64f, 64f, 0f, true, false, 128f, 0f)
                close()
            }
        }.build()
        return _At!!
    }

@Suppress("ObjectPropertyName")
private var _At: ImageVector? = null
