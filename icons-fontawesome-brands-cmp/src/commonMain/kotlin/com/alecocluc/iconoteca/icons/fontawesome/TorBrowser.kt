package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.TorBrowser: ImageVector
    get() {
        if (_TorBrowser != null) {
            return _TorBrowser!!
        }
        _TorBrowser = ImageVector.Builder(
            name = "TorBrowser",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(256.5f, 465.4f)
                lineToRelative(0f, -31f)
                curveToRelative(98.3f, -0.3f, 177.9f, -80f, 177.9f, -178.4f)
                reflectiveCurveTo(354.8f, 77.9f, 256.5f, 77.6f)
                lineToRelative(0f, -31f)
                curveTo(372f, 46.8f, 465.4f, 140.5f, 465.4f, 256f)
                reflectiveCurveTo(372f, 465.2f, 256.5f, 465.4f)
                close()
                moveToRelative(0f, -108.6f)
                curveToRelative(55.4f, -0.3f, 100.3f, -45.3f, 100.3f, -100.8f)
                reflectiveCurveTo(312f, 155.5f, 256.5f, 155.2f)
                lineToRelative(0f, -31f)
                curveToRelative(72.6f, 0.3f, 131.4f, 59.2f, 131.4f, 131.8f)
                reflectiveCurveTo(329.1f, 387.6f, 256.5f, 387.8f)
                lineToRelative(0f, -31f)
                close()
                moveToRelative(0f, -155.1f)
                curveToRelative(29.7f, 0.3f, 53.8f, 24.5f, 53.8f, 54.3f)
                reflectiveCurveToRelative(-24f, 54f, -53.8f, 54.3f)
                lineToRelative(0f, -108.6f)
                close()
                moveTo(0f, 256f)
                arcToRelative(256f, 256f, 0f, true, false, 512f, 0f)
                arcToRelative(256f, 256f, 0f, true, false, -512f, 0f)
                close()
            }
        }.build()
        return _TorBrowser!!
    }

@Suppress("ObjectPropertyName")
private var _TorBrowser: ImageVector? = null
