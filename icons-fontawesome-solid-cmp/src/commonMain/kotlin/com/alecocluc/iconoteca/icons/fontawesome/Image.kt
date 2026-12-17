package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Image: ImageVector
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
                moveTo(64f, 32f)
                curveTo(28.7f, 32f, 0f, 60.7f, 0f, 96f)
                lineTo(0f, 416f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(320f, 0f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -320f)
                curveToRelative(0f, -35.3f, -28.7f, -64f, -64f, -64f)
                lineTo(64f, 32f)
                close()
                moveToRelative(64f, 80f)
                arcToRelative(48f, 48f, 0f, true, true, 0f, 96f)
                arcToRelative(48f, 48f, 0f, true, true, 0f, -96f)
                close()
                moveTo(272f, 224f)
                curveToRelative(8.4f, 0f, 16.1f, 4.4f, 20.5f, 11.5f)
                lineToRelative(88f, 144f)
                curveToRelative(4.5f, 7.4f, 4.7f, 16.7f, 0.5f, 24.3f)
                reflectiveCurveTo(368.7f, 416f, 360f, 416f)
                lineTo(88f, 416f)
                curveToRelative(-8.9f, 0f, -17.2f, -5f, -21.3f, -12.9f)
                reflectiveCurveToRelative(-3.5f, -17.5f, 1.6f, -24.8f)
                lineToRelative(56f, -80f)
                curveToRelative(4.5f, -6.4f, 11.8f, -10.2f, 19.7f, -10.2f)
                reflectiveCurveToRelative(15.2f, 3.8f, 19.7f, 10.2f)
                lineToRelative(26.4f, 37.8f)
                lineToRelative(61.4f, -100.5f)
                curveToRelative(4.4f, -7.1f, 12.1f, -11.5f, 20.5f, -11.5f)
                close()
            }
        }.build()
        return _Image!!
    }

@Suppress("ObjectPropertyName")
private var _Image: ImageVector? = null
