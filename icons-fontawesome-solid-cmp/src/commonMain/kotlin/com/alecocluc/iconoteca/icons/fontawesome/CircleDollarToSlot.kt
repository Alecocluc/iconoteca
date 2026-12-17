package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.CircleDollarToSlot: ImageVector
    get() {
        if (_CircleDollarToSlot != null) {
            return _CircleDollarToSlot!!
        }
        _CircleDollarToSlot = ImageVector.Builder(
            name = "CircleDollarToSlot",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(96f, 224f)
                arcToRelative(192f, 192f, 0f, true, true, 384f, 0f)
                arcToRelative(192f, 192f, 0f, true, true, -384f, 0f)
                close()
                moveToRelative(176f, -92f)
                lineToRelative(0f, 4f)
                curveToRelative(-28.8f, 0.3f, -52f, 23.7f, -52f, 52.5f)
                curveToRelative(0f, 25.7f, 18.5f, 47.6f, 43.9f, 51.8f)
                lineToRelative(41.7f, 7f)
                curveToRelative(6f, 1f, 10.4f, 6.2f, 10.4f, 12.3f)
                curveToRelative(0f, 6.9f, -5.6f, 12.5f, -12.5f, 12.5f)
                lineTo(248f, 272f)
                curveToRelative(-11f, 0f, -20f, 9f, -20f, 20f)
                reflectiveCurveToRelative(9f, 20f, 20f, 20f)
                lineToRelative(24f, 0f)
                lineToRelative(0f, 4f)
                curveToRelative(0f, 11f, 9f, 20f, 20f, 20f)
                reflectiveCurveToRelative(20f, -9f, 20f, -20f)
                lineToRelative(0f, -4.7f)
                curveToRelative(25f, -4.1f, 44f, -25.7f, 44f, -51.8f)
                curveToRelative(0f, -25.7f, -18.5f, -47.6f, -43.9f, -51.8f)
                lineToRelative(-41.7f, -7f)
                curveToRelative(-6f, -1f, -10.4f, -6.2f, -10.4f, -12.3f)
                curveToRelative(0f, -6.9f, 5.6f, -12.5f, 12.5f, -12.5f)
                lineToRelative(47.5f, 0f)
                curveToRelative(11f, 0f, 20f, -9f, 20f, -20f)
                reflectiveCurveToRelative(-9f, -20f, -20f, -20f)
                lineToRelative(-8f, 0f)
                lineToRelative(0f, -4f)
                curveToRelative(0f, -11f, -9f, -20f, -20f, -20f)
                reflectiveCurveToRelative(-20f, 9f, -20f, 20f)
                close()
                moveTo(48f, 344f)
                lineToRelative(0f, 104f)
                curveToRelative(0f, 8.8f, 7.2f, 16f, 16f, 16f)
                lineToRelative(448f, 0f)
                curveToRelative(8.8f, 0f, 16f, -7.2f, 16f, -16f)
                lineToRelative(0f, -104f)
                curveToRelative(0f, -13.3f, 10.7f, -24f, 24f, -24f)
                reflectiveCurveToRelative(24f, 10.7f, 24f, 24f)
                lineToRelative(0f, 104f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                lineTo(64f, 512f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineTo(0f, 344f)
                curveToRelative(0f, -13.3f, 10.7f, -24f, 24f, -24f)
                reflectiveCurveToRelative(24f, 10.7f, 24f, 24f)
                close()
            }
        }.build()
        return _CircleDollarToSlot!!
    }

@Suppress("ObjectPropertyName")
private var _CircleDollarToSlot: ImageVector? = null
