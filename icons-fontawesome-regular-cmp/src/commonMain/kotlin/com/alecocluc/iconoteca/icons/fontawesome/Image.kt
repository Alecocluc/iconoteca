package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Regular.Image: ImageVector
    get() {
        if (_Image != null) {
            return _Image!!
        }
        _Image = ImageVector.Builder(
            name = "Image",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64f, 80f)
                curveToRelative(-8.8f, 0f, -16f, 7.2f, -16f, 16f)
                lineToRelative(0f, 320f)
                curveToRelative(0f, 8.8f, 7.2f, 16f, 16f, 16f)
                lineToRelative(320f, 0f)
                curveToRelative(8.8f, 0f, 16f, -7.2f, 16f, -16f)
                lineToRelative(0f, -320f)
                curveToRelative(0f, -8.8f, -7.2f, -16f, -16f, -16f)
                lineTo(64f, 80f)
                close()
                moveTo(0f, 96f)
                curveTo(0f, 60.7f, 28.7f, 32f, 64f, 32f)
                lineToRelative(320f, 0f)
                curveToRelative(35.3f, 0f, 64f, 28.7f, 64f, 64f)
                lineToRelative(0f, 320f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                lineTo(64f, 480f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineTo(0f, 96f)
                close()
                moveToRelative(128f, 32f)
                arcToRelative(32f, 32f, 0f, true, true, 0f, 64f)
                arcToRelative(32f, 32f, 0f, true, true, 0f, -64f)
                close()
                moveToRelative(136f, 72f)
                curveToRelative(8.5f, 0f, 16.4f, 4.5f, 20.7f, 11.8f)
                lineToRelative(80f, 136f)
                curveToRelative(4.4f, 7.4f, 4.4f, 16.6f, 0.1f, 24.1f)
                reflectiveCurveTo(352.6f, 384f, 344f, 384f)
                lineToRelative(-240f, 0f)
                curveToRelative(-8.9f, 0f, -17.2f, -5f, -21.3f, -12.9f)
                reflectiveCurveToRelative(-3.5f, -17.5f, 1.6f, -24.8f)
                lineToRelative(56f, -80f)
                curveToRelative(4.5f, -6.4f, 11.8f, -10.2f, 19.7f, -10.2f)
                reflectiveCurveToRelative(15.2f, 3.8f, 19.7f, 10.2f)
                lineToRelative(17.2f, 24.6f)
                lineToRelative(46.5f, -79f)
                curveToRelative(4.3f, -7.3f, 12.2f, -11.8f, 20.7f, -11.8f)
                close()
            }
        }.build()
        return _Image!!
    }

@Suppress("ObjectPropertyName")
private var _Image: ImageVector? = null
