package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Regular.ClosedCaptioning: ImageVector
    get() {
        if (_ClosedCaptioning != null) {
            return _ClosedCaptioning!!
        }
        _ClosedCaptioning = ImageVector.Builder(
            name = "ClosedCaptioning",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(448f, 112f)
                curveToRelative(8.8f, 0f, 16f, 7.2f, 16f, 16f)
                lineToRelative(0f, 256f)
                curveToRelative(0f, 8.8f, -7.2f, 16f, -16f, 16f)
                lineTo(64f, 400f)
                curveToRelative(-8.8f, 0f, -16f, -7.2f, -16f, -16f)
                lineToRelative(0f, -256f)
                curveToRelative(0f, -8.8f, 7.2f, -16f, 16f, -16f)
                lineToRelative(384f, 0f)
                close()
                moveTo(64f, 64f)
                curveTo(28.7f, 64f, 0f, 92.7f, 0f, 128f)
                lineTo(0f, 384f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(384f, 0f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -256f)
                curveToRelative(0f, -35.3f, -28.7f, -64f, -64f, -64f)
                lineTo(64f, 64f)
                close()
                moveToRelative(88f, 144f)
                lineToRelative(32f, 0f)
                curveToRelative(4.4f, 0f, 8f, 3.6f, 8f, 8f)
                curveToRelative(0f, 13.3f, 10.7f, 24f, 24f, 24f)
                reflectiveCurveToRelative(24f, -10.7f, 24f, -24f)
                curveToRelative(0f, -30.9f, -25.1f, -56f, -56f, -56f)
                lineToRelative(-32f, 0f)
                curveToRelative(-30.9f, 0f, -56f, 25.1f, -56f, 56f)
                lineToRelative(0f, 80f)
                curveToRelative(0f, 30.9f, 25.1f, 56f, 56f, 56f)
                lineToRelative(32f, 0f)
                curveToRelative(30.9f, 0f, 56f, -25.1f, 56f, -56f)
                curveToRelative(0f, -13.3f, -10.7f, -24f, -24f, -24f)
                reflectiveCurveToRelative(-24f, 10.7f, -24f, 24f)
                curveToRelative(0f, 4.4f, -3.6f, 8f, -8f, 8f)
                lineToRelative(-32f, 0f)
                curveToRelative(-4.4f, 0f, -8f, -3.6f, -8f, -8f)
                lineToRelative(0f, -80f)
                curveToRelative(0f, -4.4f, 3.6f, -8f, 8f, -8f)
                close()
                moveToRelative(168f, 8f)
                curveToRelative(0f, -4.4f, 3.6f, -8f, 8f, -8f)
                lineToRelative(32f, 0f)
                curveToRelative(4.4f, 0f, 8f, 3.6f, 8f, 8f)
                curveToRelative(0f, 13.3f, 10.7f, 24f, 24f, 24f)
                reflectiveCurveToRelative(24f, -10.7f, 24f, -24f)
                curveToRelative(0f, -30.9f, -25.1f, -56f, -56f, -56f)
                lineToRelative(-32f, 0f)
                curveToRelative(-30.9f, 0f, -56f, 25.1f, -56f, 56f)
                lineToRelative(0f, 80f)
                curveToRelative(0f, 30.9f, 25.1f, 56f, 56f, 56f)
                lineToRelative(32f, 0f)
                curveToRelative(30.9f, 0f, 56f, -25.1f, 56f, -56f)
                curveToRelative(0f, -13.3f, -10.7f, -24f, -24f, -24f)
                reflectiveCurveToRelative(-24f, 10.7f, -24f, 24f)
                curveToRelative(0f, 4.4f, -3.6f, 8f, -8f, 8f)
                lineToRelative(-32f, 0f)
                curveToRelative(-4.4f, 0f, -8f, -3.6f, -8f, -8f)
                lineToRelative(0f, -80f)
                close()
            }
        }.build()
        return _ClosedCaptioning!!
    }

@Suppress("ObjectPropertyName")
private var _ClosedCaptioning: ImageVector? = null
