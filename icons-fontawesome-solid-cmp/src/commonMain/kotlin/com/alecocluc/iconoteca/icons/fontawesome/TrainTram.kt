package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.TrainTram: ImageVector
    get() {
        if (_TrainTram != null) {
            return _TrainTram!!
        }
        _TrainTram = ImageVector.Builder(
            name = "TrainTram",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 8f)
                curveTo(0f, -5.3f, 10.7f, -16f, 24f, -16f)
                lineToRelative(336f, 0f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                lineToRelative(0f, 32f)
                curveToRelative(0f, 13.3f, -10.7f, 24f, -24f, 24f)
                reflectiveCurveToRelative(-24f, -10.7f, -24f, -24f)
                lineToRelative(0f, -8f)
                lineToRelative(-120f, 0f)
                lineToRelative(0f, 64f)
                lineToRelative(40f, 0f)
                curveToRelative(53f, 0f, 96f, 43f, 96f, 96f)
                lineToRelative(0f, 160f)
                curveToRelative(0f, 31.2f, -14.9f, 59f, -38f, 76.5f)
                lineToRelative(64.3f, 76f)
                curveToRelative(8.6f, 10.1f, 7.3f, 25.3f, -2.8f, 33.8f)
                reflectiveCurveToRelative(-25.3f, 7.3f, -33.8f, -2.8f)
                lineToRelative(-74.6f, -88.1f)
                curveToRelative(-3.6f, 0.4f, -7.3f, 0.6f, -11.1f, 0.6f)
                lineToRelative(-128f, 0f)
                curveToRelative(-3.8f, 0f, -7.5f, -0.2f, -11.1f, -0.6f)
                lineTo(42.3f, 535.5f)
                curveToRelative(-8.6f, 10.1f, -23.7f, 11.4f, -33.8f, 2.8f)
                reflectiveCurveToRelative(-11.4f, -23.7f, -2.8f, -33.8f)
                lineToRelative(64.3f, -76f)
                curveTo(46.9f, 411f, 32f, 383.2f, 32f, 352f)
                lineToRelative(0f, -160f)
                curveToRelative(0f, -53f, 43f, -96f, 96f, -96f)
                lineToRelative(40f, 0f)
                lineToRelative(0f, -64f)
                lineToRelative(-120f, 0f)
                lineToRelative(0f, 8f)
                curveToRelative(0f, 13.3f, -10.7f, 24f, -24f, 24f)
                reflectiveCurveTo(0f, 53.3f, 0f, 40f)
                lineTo(0f, 8f)
                close()
                moveTo(128f, 160f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                lineToRelative(0f, 32f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                lineToRelative(128f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -32f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                lineToRelative(-128f, 0f)
                close()
                moveToRelative(32f, 192f)
                arcToRelative(32f, 32f, 0f, true, false, -64f, 0f)
                arcToRelative(32f, 32f, 0f, true, false, 64f, 0f)
                close()
                moveToRelative(96f, 32f)
                arcToRelative(32f, 32f, 0f, true, false, 0f, -64f)
                arcToRelative(32f, 32f, 0f, true, false, 0f, 64f)
                close()
            }
        }.build()
        return _TrainTram!!
    }

@Suppress("ObjectPropertyName")
private var _TrainTram: ImageVector? = null
