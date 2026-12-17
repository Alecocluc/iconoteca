package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Sleigh: ImageVector
    get() {
        if (_Sleigh != null) {
            return _Sleigh!!
        }
        _Sleigh = ImageVector.Builder(
            name = "Sleigh",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64f, 32f)
                curveTo(46.3f, 32f, 32f, 46.3f, 32f, 64f)
                reflectiveCurveTo(46.3f, 96f, 64f, 96f)
                lineToRelative(0f, 160f)
                curveToRelative(0f, 41.8f, 26.7f, 77.4f, 64f, 90.5f)
                lineToRelative(0f, 69.5f)
                lineToRelative(-72f, 0f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                reflectiveCurveToRelative(10.7f, 24f, 24f, 24f)
                lineToRelative(504f, 0f)
                curveToRelative(44.2f, 0f, 80f, -35.8f, 80f, -80f)
                lineToRelative(0f, -8f)
                curveToRelative(0f, -13.3f, -10.7f, -24f, -24f, -24f)
                reflectiveCurveToRelative(-24f, 10.7f, -24f, 24f)
                lineToRelative(0f, 8f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                lineToRelative(-80f, 0f)
                lineToRelative(0f, -64f)
                curveToRelative(53f, 0f, 96f, -43f, 96f, -96f)
                lineToRelative(0f, -96f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                lineToRelative(-32f, 0f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                lineToRelative(0f, 32f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                lineToRelative(-48.9f, 0f)
                curveToRelative(-48.5f, 0f, -92.8f, -27.4f, -114.5f, -70.8f)
                lineToRelative(-25.2f, -50.5f)
                curveTo(237.7f, 59.4f, 193.4f, 32f, 144.9f, 32f)
                lineTo(64f, 32f)
                close()
                moveTo(432f, 416f)
                lineToRelative(-256f, 0f)
                lineToRelative(0f, -64f)
                lineToRelative(256f, 0f)
                lineToRelative(0f, 64f)
                close()
            }
        }.build()
        return _Sleigh!!
    }

@Suppress("ObjectPropertyName")
private var _Sleigh: ImageVector? = null
