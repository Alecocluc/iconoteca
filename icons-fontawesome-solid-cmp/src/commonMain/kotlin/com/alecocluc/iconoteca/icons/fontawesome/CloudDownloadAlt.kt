package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.CloudDownloadAlt: ImageVector
    get() {
        if (_CloudDownloadAlt != null) {
            return _CloudDownloadAlt!!
        }
        _CloudDownloadAlt = ImageVector.Builder(
            name = "CloudDownloadAlt",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(144f, 480f)
                curveToRelative(-79.5f, 0f, -144f, -64.5f, -144f, -144f)
                curveToRelative(0f, -63.4f, 41f, -117.2f, 97.9f, -136.5f)
                curveToRelative(-1.3f, -7.7f, -1.9f, -15.5f, -1.9f, -23.5f)
                curveToRelative(0f, -79.5f, 64.5f, -144f, 144f, -144f)
                curveToRelative(55.4f, 0f, 103.5f, 31.3f, 127.6f, 77.1f)
                curveToRelative(14.2f, -8.3f, 30.8f, -13.1f, 48.4f, -13.1f)
                curveToRelative(53f, 0f, 96f, 43f, 96f, 96f)
                curveToRelative(0f, 15.7f, -3.8f, 30.6f, -10.5f, 43.7f)
                curveToRelative(44f, 20.3f, 74.5f, 64.7f, 74.5f, 116.3f)
                curveToRelative(0f, 70.7f, -57.3f, 128f, -128f, 128f)
                lineToRelative(-304f, 0f)
                close()
                moveTo(377f, 313f)
                curveToRelative(9.4f, -9.4f, 9.4f, -24.6f, 0f, -33.9f)
                reflectiveCurveToRelative(-24.6f, -9.4f, -33.9f, 0f)
                lineToRelative(-31f, 31f)
                lineToRelative(0f, -102.1f)
                curveToRelative(0f, -13.3f, -10.7f, -24f, -24f, -24f)
                reflectiveCurveToRelative(-24f, 10.7f, -24f, 24f)
                lineToRelative(0f, 102.1f)
                lineToRelative(-31f, -31f)
                curveToRelative(-9.4f, -9.4f, -24.6f, -9.4f, -33.9f, 0f)
                reflectiveCurveToRelative(-9.4f, 24.6f, 0f, 33.9f)
                lineToRelative(72f, 72f)
                curveToRelative(9.4f, 9.4f, 24.6f, 9.4f, 33.9f, 0f)
                lineToRelative(72f, -72f)
                close()
            }
        }.build()
        return _CloudDownloadAlt!!
    }

@Suppress("ObjectPropertyName")
private var _CloudDownloadAlt: ImageVector? = null
