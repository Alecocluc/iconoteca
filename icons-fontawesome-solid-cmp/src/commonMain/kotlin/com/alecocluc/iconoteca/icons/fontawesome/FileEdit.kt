package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.FileEdit: ImageVector
    get() {
        if (_FileEdit != null) {
            return _FileEdit!!
        }
        _FileEdit = ImageVector.Builder(
            name = "FileEdit",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128.1f, 0f)
                curveToRelative(-35.3f, 0f, -64f, 28.7f, -64f, 64f)
                lineToRelative(0f, 384f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(146.2f, 0f)
                lineToRelative(10.9f, -54.5f)
                curveToRelative(4.3f, -21.7f, 15f, -41.6f, 30.6f, -57.2f)
                lineToRelative(132.2f, -132.2f)
                lineToRelative(0f, -97.5f)
                curveToRelative(0f, -17f, -6.7f, -33.3f, -18.7f, -45.3f)
                lineTo(322.8f, 18.7f)
                curveTo(310.8f, 6.7f, 294.5f, 0f, 277.6f, 0f)
                lineTo(128.1f, 0f)
                close()
                moveTo(389.6f, 176f)
                lineToRelative(-93.5f, 0f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                lineToRelative(0f, -93.5f)
                lineToRelative(117.5f, 117.5f)
                close()
                moveTo(332.3f, 466.9f)
                lineToRelative(-11.9f, 59.6f)
                curveToRelative(-0.2f, 0.9f, -0.3f, 1.9f, -0.3f, 2.9f)
                curveToRelative(0f, 8f, 6.5f, 14.6f, 14.6f, 14.6f)
                curveToRelative(1f, 0f, 1.9f, -0.1f, 2.9f, -0.3f)
                lineToRelative(59.6f, -11.9f)
                curveToRelative(12.4f, -2.5f, 23.8f, -8.6f, 32.7f, -17.5f)
                lineToRelative(118.9f, -118.9f)
                lineToRelative(-80f, -80f)
                lineToRelative(-118.9f, 118.9f)
                curveToRelative(-8.9f, 8.9f, -15f, 20.3f, -17.5f, 32.7f)
                close()
                moveToRelative(267.8f, -123f)
                curveToRelative(22.1f, -22.1f, 22.1f, -57.9f, 0f, -80f)
                reflectiveCurveToRelative(-57.9f, -22.1f, -80f, 0f)
                lineToRelative(-28.8f, 28.8f)
                lineToRelative(80f, 80f)
                lineToRelative(28.8f, -28.8f)
                close()
            }
        }.build()
        return _FileEdit!!
    }

@Suppress("ObjectPropertyName")
private var _FileEdit: ImageVector? = null
