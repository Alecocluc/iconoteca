package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.MaskFace: ImageVector
    get() {
        if (_MaskFace != null) {
            return _MaskFace!!
        }
        _MaskFace = ImageVector.Builder(
            name = "MaskFace",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(320f, 64f)
                curveToRelative(-27.2f, 0f, -53.8f, 8f, -76.4f, 23.1f)
                lineToRelative(-37.1f, 24.8f)
                curveToRelative(-15.8f, 10.5f, -34.3f, 16.1f, -53.3f, 16.1f)
                lineTo(64f, 128f)
                curveToRelative(-35.3f, 0f, -64f, 28.7f, -64f, 64f)
                lineToRelative(0f, 78.7f)
                curveToRelative(0f, 62.6f, 45.2f, 116f, 107f, 126.3f)
                lineToRelative(97.9f, 16.3f)
                curveToRelative(33f, 22f, 72.6f, 34.7f, 115.1f, 34.7f)
                reflectiveCurveToRelative(82.2f, -12.8f, 115.1f, -34.7f)
                lineTo(533f, 396.9f)
                curveToRelative(61.7f, -10.3f, 107f, -63.7f, 107f, -126.3f)
                lineToRelative(0f, -78.7f)
                curveToRelative(0f, -35.3f, -28.7f, -64f, -64f, -64f)
                lineToRelative(-89.2f, 0f)
                curveToRelative(-19f, 0f, -37.5f, -5.6f, -53.3f, -16.1f)
                lineTo(396.4f, 87.1f)
                curveTo(373.8f, 72f, 347.2f, 64f, 320f, 64f)
                close()
                moveTo(135.9f, 336.9f)
                lineToRelative(-18.4f, -3.1f)
                curveTo(86.6f, 328.7f, 64f, 302f, 64f, 270.7f)
                lineToRelative(0f, -78.7f)
                lineToRelative(48f, 0f)
                lineToRelative(0f, 48f)
                curveToRelative(0f, 35f, 8.6f, 67.9f, 23.9f, 96.9f)
                close()
                moveToRelative(386.6f, -3.1f)
                lineToRelative(-18.4f, 3.1f)
                curveTo(519.4f, 307.9f, 528f, 275f, 528f, 240f)
                lineToRelative(0f, -48f)
                lineToRelative(48f, 0f)
                lineToRelative(0f, 78.7f)
                curveToRelative(0f, 31.3f, -22.6f, 58f, -53.5f, 63.1f)
                close()
                moveTo(192f, 232f)
                curveToRelative(0f, -13.3f, 10.7f, -24f, 24f, -24f)
                lineToRelative(208f, 0f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                reflectiveCurveToRelative(-10.7f, 24f, -24f, 24f)
                lineToRelative(-208f, 0f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                close()
                moveToRelative(56f, 56f)
                lineToRelative(144f, 0f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                reflectiveCurveToRelative(-10.7f, 24f, -24f, 24f)
                lineToRelative(-144f, 0f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                reflectiveCurveToRelative(10.7f, -24f, 24f, -24f)
                close()
            }
        }.build()
        return _MaskFace!!
    }

@Suppress("ObjectPropertyName")
private var _MaskFace: ImageVector? = null
