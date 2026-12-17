package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.TrainSubway: ImageVector
    get() {
        if (_TrainSubway != null) {
            return _TrainSubway!!
        }
        _TrainSubway = ImageVector.Builder(
            name = "TrainSubway",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 96f)
                curveTo(0f, 43f, 43f, 0f, 96f, 0f)
                lineTo(288f, 0f)
                curveToRelative(53f, 0f, 96f, 43f, 96f, 96f)
                lineToRelative(0f, 256f)
                curveToRelative(0f, 40.1f, -24.6f, 74.5f, -59.5f, 88.8f)
                lineToRelative(53.9f, 63.7f)
                curveToRelative(8.6f, 10.1f, 7.3f, 25.3f, -2.8f, 33.8f)
                reflectiveCurveToRelative(-25.3f, 7.3f, -33.8f, -2.8f)
                lineToRelative(-74f, -87.5f)
                lineToRelative(-151.3f, 0f)
                lineToRelative(-74f, 87.5f)
                curveToRelative(-8.6f, 10.1f, -23.7f, 11.4f, -33.8f, 2.8f)
                reflectiveCurveToRelative(-11.4f, -23.7f, -2.8f, -33.8f)
                lineToRelative(53.9f, -63.7f)
                curveTo(24.6f, 426.5f, 0f, 392.1f, 0f, 352f)
                lineTo(0f, 96f)
                close()
                moveToRelative(64f, 32f)
                lineToRelative(0f, 96f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                lineToRelative(72f, 0f)
                lineToRelative(0f, -160f)
                lineToRelative(-72f, 0f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                close()
                moveTo(216f, 256f)
                lineToRelative(72f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -96f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                lineToRelative(-72f, 0f)
                lineToRelative(0f, 160f)
                close()
                moveTo(96f, 384f)
                arcToRelative(32f, 32f, 0f, true, false, 0f, -64f)
                arcToRelative(32f, 32f, 0f, true, false, 0f, 64f)
                close()
                moveToRelative(224f, -32f)
                arcToRelative(32f, 32f, 0f, true, false, -64f, 0f)
                arcToRelative(32f, 32f, 0f, true, false, 64f, 0f)
                close()
            }
        }.build()
        return _TrainSubway!!
    }

@Suppress("ObjectPropertyName")
private var _TrainSubway: ImageVector? = null
