package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.FileCircleXmark: ImageVector
    get() {
        if (_FileCircleXmark != null) {
            return _FileCircleXmark!!
        }
        _FileCircleXmark = ImageVector.Builder(
            name = "FileCircleXmark",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(96f, 0f)
                curveTo(60.7f, 0f, 32f, 28.7f, 32f, 64f)
                lineToRelative(0f, 384f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(180f, 0f)
                curveToRelative(-22.7f, -31.5f, -36f, -70.2f, -36f, -112f)
                curveToRelative(0f, -100.6f, 77.4f, -183.2f, 176f, -191.3f)
                lineToRelative(0f, -38.1f)
                curveToRelative(0f, -17f, -6.7f, -33.3f, -18.7f, -45.3f)
                lineTo(290.7f, 18.7f)
                curveTo(278.7f, 6.7f, 262.5f, 0f, 245.5f, 0f)
                lineTo(96f, 0f)
                close()
                moveTo(357.5f, 176f)
                lineTo(264f, 176f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                lineTo(240f, 58.5f)
                lineTo(357.5f, 176f)
                close()
                moveTo(432f, 544f)
                arcToRelative(144f, 144f, 0f, true, false, 0f, -288f)
                arcToRelative(144f, 144f, 0f, true, false, 0f, 288f)
                close()
                moveToRelative(59.3f, -180.7f)
                lineToRelative(-36.7f, 36.7f)
                lineToRelative(36.7f, 36.7f)
                curveToRelative(6.2f, 6.2f, 6.2f, 16.4f, 0f, 22.6f)
                reflectiveCurveToRelative(-16.4f, 6.2f, -22.6f, 0f)
                lineToRelative(-36.7f, -36.7f)
                lineToRelative(-36.7f, 36.7f)
                curveToRelative(-6.2f, 6.2f, -16.4f, 6.2f, -22.6f, 0f)
                reflectiveCurveToRelative(-6.2f, -16.4f, 0f, -22.6f)
                lineToRelative(36.7f, -36.7f)
                lineToRelative(-36.7f, -36.7f)
                curveToRelative(-6.2f, -6.2f, -6.2f, -16.4f, 0f, -22.6f)
                reflectiveCurveToRelative(16.4f, -6.2f, 22.6f, 0f)
                lineToRelative(36.7f, 36.7f)
                lineToRelative(36.7f, -36.7f)
                curveToRelative(6.2f, -6.2f, 16.4f, -6.2f, 22.6f, 0f)
                reflectiveCurveToRelative(6.2f, 16.4f, 0f, 22.6f)
                close()
            }
        }.build()
        return _FileCircleXmark!!
    }

@Suppress("ObjectPropertyName")
private var _FileCircleXmark: ImageVector? = null
