package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.ShuttleVan: ImageVector
    get() {
        if (_ShuttleVan != null) {
            return _ShuttleVan!!
        }
        _ShuttleVan = ImageVector.Builder(
            name = "ShuttleVan",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64f, 64f)
                curveTo(28.7f, 64f, 0f, 92.7f, 0f, 128f)
                lineTo(0f, 336f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(0.4f, 0f)
                curveToRelative(4f, 44.9f, 41.7f, 80f, 87.6f, 80f)
                reflectiveCurveToRelative(83.6f, -35.1f, 87.6f, -80f)
                lineToRelative(104.7f, 0f)
                curveToRelative(4f, 44.9f, 41.7f, 80f, 87.6f, 80f)
                curveToRelative(46.1f, 0f, 83.9f, -35.4f, 87.7f, -80.5f)
                curveToRelative(31.7f, -3.8f, 56.3f, -30.8f, 56.3f, -63.5f)
                lineToRelative(0f, -101.3f)
                curveToRelative(0f, -13.8f, -4.5f, -27.3f, -12.8f, -38.4f)
                lineToRelative(-80f, -106.7f)
                curveTo(471.1f, 73.5f, 452.1f, 64f, 432f, 64f)
                lineTo(64f, 64f)
                close()
                moveTo(504f, 224f)
                lineToRelative(-120f, 0f)
                lineToRelative(0f, -96f)
                lineToRelative(48f, 0f)
                lineToRelative(72f, 96f)
                close()
                moveTo(64f, 224f)
                lineToRelative(0f, -96f)
                lineToRelative(96f, 0f)
                lineToRelative(0f, 96f)
                lineToRelative(-96f, 0f)
                close()
                moveToRelative(160f, 0f)
                lineToRelative(0f, -96f)
                lineToRelative(96f, 0f)
                lineToRelative(0f, 96f)
                lineToRelative(-96f, 0f)
                close()
                moveTo(392f, 392f)
                arcToRelative(40f, 40f, 0f, true, true, 80f, 0f)
                arcToRelative(40f, 40f, 0f, true, true, -80f, 0f)
                close()
                moveTo(152f, 352f)
                arcToRelative(40f, 40f, 0f, true, true, 0f, 80f)
                arcToRelative(40f, 40f, 0f, true, true, 0f, -80f)
                close()
            }
        }.build()
        return _ShuttleVan!!
    }

@Suppress("ObjectPropertyName")
private var _ShuttleVan: ImageVector? = null
