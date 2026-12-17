package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.CheckToSlot: ImageVector
    get() {
        if (_CheckToSlot != null) {
            return _CheckToSlot!!
        }
        _CheckToSlot = ImageVector.Builder(
            name = "CheckToSlot",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(552f, 288f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                lineToRelative(0f, 104f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                lineTo(64f, 480f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineTo(0f, 312f)
                curveToRelative(0f, -13.3f, 10.7f, -24f, 24f, -24f)
                reflectiveCurveToRelative(24f, 10.7f, 24f, 24f)
                lineToRelative(0f, 104f)
                curveToRelative(0f, 8.8f, 7.2f, 16f, 16f, 16f)
                lineToRelative(448f, 0f)
                curveToRelative(8.8f, 0f, 16f, -7.2f, 16f, -16f)
                lineToRelative(0f, -104f)
                curveToRelative(0f, -13.3f, 10.7f, -24f, 24f, -24f)
                close()
                moveTo(416f, 32f)
                curveToRelative(35.3f, 0f, 64f, 28.7f, 64f, 64f)
                lineToRelative(0f, 224f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                lineToRelative(-256f, 0f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineTo(96f, 96f)
                curveToRelative(0f, -35.3f, 28.7f, -64f, 64f, -64f)
                lineToRelative(256f, 0f)
                close()
                moveToRelative(-37.1f, 84.6f)
                curveToRelative(-10.7f, -7.8f, -25.7f, -5.4f, -33.5f, 5.3f)
                lineToRelative(-85.6f, 117.7f)
                lineToRelative(-26.5f, -27.4f)
                curveToRelative(-9.2f, -9.5f, -24.4f, -9.8f, -33.9f, -0.6f)
                curveToRelative(-9.5f, 9.2f, -9.8f, 24.4f, -0.6f, 33.9f)
                lineToRelative(46.4f, 48f)
                curveToRelative(4.9f, 5.1f, 11.8f, 7.8f, 18.9f, 7.3f)
                reflectiveCurveToRelative(13.6f, -4.1f, 17.8f, -9.8f)
                lineTo(384.2f, 150.1f)
                curveToRelative(7.8f, -10.7f, 5.4f, -25.7f, -5.3f, -33.5f)
                close()
            }
        }.build()
        return _CheckToSlot!!
    }

@Suppress("ObjectPropertyName")
private var _CheckToSlot: ImageVector? = null
