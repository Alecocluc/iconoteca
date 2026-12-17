package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.OilWell: ImageVector
    get() {
        if (_OilWell != null) {
            return _OilWell!!
        }
        _OilWell = ImageVector.Builder(
            name = "OilWell",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(528.3f, 61.3f)
                curveToRelative(-11.4f, -42.7f, -55.3f, -68f, -98f, -56.6f)
                lineTo(414.9f, 8.8f)
                curveTo(397.8f, 13.4f, 387.7f, 31f, 392.3f, 48f)
                lineToRelative(24.5f, 91.4f)
                lineToRelative(-108.2f, 28.1f)
                lineToRelative(-6.3f, -18.1f)
                curveTo(297.7f, 136.6f, 285.6f, 128f, 272f, 128f)
                reflectiveCurveToRelative(-25.7f, 8.6f, -30.2f, 21.4f)
                lineToRelative(-13.6f, 39f)
                lineToRelative(-132.2f, 34.3f)
                lineToRelative(0f, -38.6f)
                curveToRelative(0f, -13.3f, -10.7f, -24f, -24f, -24f)
                reflectiveCurveToRelative(-24f, 10.7f, -24f, 24f)
                lineToRelative(0f, 264f)
                lineToRelative(-16f, 0f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                reflectiveCurveToRelative(14.3f, 32f, 32f, 32f)
                lineToRelative(512f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                lineToRelative(-137.3f, 0f)
                lineToRelative(-61.4f, -175.4f)
                lineToRelative(-62.2f, 16.1f)
                lineToRelative(22.1f, 63.2f)
                lineToRelative(-66.6f, 0f)
                lineToRelative(19.9f, -56.9f)
                lineToRelative(-74.6f, 19.3f)
                lineToRelative(-46.7f, 133.5f)
                lineToRelative(-41.3f, 0f)
                lineToRelative(0f, -159.2f)
                lineToRelative(337.4f, -87.5f)
                lineToRelative(25.2f, 94f)
                curveToRelative(4.6f, 17.1f, 22.1f, 27.2f, 39.2f, 22.6f)
                lineToRelative(15.5f, -4.1f)
                curveToRelative(42.7f, -11.4f, 68f, -55.3f, 56.6f, -98f)
                lineTo(528.3f, 61.3f)
                close()
                moveTo(205.1f, 448f)
                lineToRelative(16.8f, -48f)
                lineToRelative(100.2f, 0f)
                lineToRelative(16.8f, 48f)
                lineToRelative(-133.8f, 0f)
                close()
            }
        }.build()
        return _OilWell!!
    }

@Suppress("ObjectPropertyName")
private var _OilWell: ImageVector? = null
