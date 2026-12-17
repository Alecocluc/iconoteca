package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.CruzeiroSign: ImageVector
    get() {
        if (_CruzeiroSign != null) {
            return _CruzeiroSign!!
        }
        _CruzeiroSign = ImageVector.Builder(
            name = "CruzeiroSign",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 96f)
                curveToRelative(-88.4f, 0f, -160f, 71.6f, -160f, 160f)
                curveToRelative(0f, 71.6f, 47.1f, 132.3f, 112f, 152.7f)
                lineTo(192f, 256f)
                curveToRelative(0f, -13.3f, 10.7f, -24f, 24f, -24f)
                curveToRelative(12.8f, 0f, 23.3f, 10.1f, 24f, 22.7f)
                curveToRelative(15.5f, -9.5f, 33.5f, -14.7f, 52.3f, -14.7f)
                lineToRelative(11.8f, 0f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                reflectiveCurveToRelative(-10.7f, 24f, -24f, 24f)
                lineToRelative(-11.8f, 0f)
                curveToRelative(-18.8f, 0f, -36.1f, 10f, -45.4f, 26.3f)
                curveToRelative(-4.5f, 7.9f, -6.9f, 16.8f, -6.9f, 25.9f)
                lineToRelative(0f, 75.8f)
                curveToRelative(42.5f, 0f, 81.1f, -16.6f, 109.8f, -43.6f)
                curveToRelative(12.9f, -12.1f, 33.1f, -11.5f, 45.2f, 1.3f)
                reflectiveCurveToRelative(11.5f, 33.1f, -1.3f, 45.2f)
                curveTo(353.7f, 456.8f, 299.5f, 480f, 240f, 480f)
                curveTo(116.3f, 480f, 16f, 379.7f, 16f, 256f)
                reflectiveCurveTo(116.3f, 32f, 240f, 32f)
                curveToRelative(59.5f, 0f, 113.7f, 23.2f, 153.7f, 61.1f)
                curveToRelative(12.9f, 12.1f, 13.4f, 32.4f, 1.3f, 45.2f)
                reflectiveCurveToRelative(-32.4f, 13.4f, -45.2f, 1.3f)
                curveTo(321.1f, 112.6f, 282.5f, 96f, 240f, 96f)
                close()
            }
        }.build()
        return _CruzeiroSign!!
    }

@Suppress("ObjectPropertyName")
private var _CruzeiroSign: ImageVector? = null
