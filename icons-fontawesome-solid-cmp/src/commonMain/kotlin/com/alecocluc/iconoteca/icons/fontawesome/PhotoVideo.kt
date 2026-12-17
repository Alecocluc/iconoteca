package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.PhotoVideo: ImageVector
    get() {
        if (_PhotoVideo != null) {
            return _PhotoVideo!!
        }
        _PhotoVideo = ImageVector.Builder(
            name = "PhotoVideo",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(192f, 64f)
                curveToRelative(0f, -35.3f, 28.7f, -64f, 64f, -64f)
                lineTo(576f, 0f)
                curveToRelative(35.3f, 0f, 64f, 28.7f, 64f, 64f)
                lineToRelative(0f, 224f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                lineToRelative(-320f, 0f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineToRelative(0f, -224f)
                close()
                moveTo(320f, 96f)
                arcToRelative(32f, 32f, 0f, true, false, -64f, 0f)
                arcToRelative(32f, 32f, 0f, true, false, 64f, 0f)
                close()
                moveToRelative(156.5f, 11.5f)
                curveTo(472.1f, 100.4f, 464.4f, 96f, 456f, 96f)
                reflectiveCurveToRelative(-16.1f, 4.4f, -20.5f, 11.5f)
                lineToRelative(-54f, 88.3f)
                lineToRelative(-17.9f, -25.6f)
                curveToRelative(-4.5f, -6.4f, -11.8f, -10.2f, -19.7f, -10.2f)
                reflectiveCurveToRelative(-15.2f, 3.8f, -19.7f, 10.2f)
                lineToRelative(-56f, 80f)
                curveToRelative(-5.1f, 7.3f, -5.8f, 16.9f, -1.6f, 24.8f)
                reflectiveCurveTo(279.1f, 288f, 288f, 288f)
                lineToRelative(256f, 0f)
                curveToRelative(8.7f, 0f, 16.7f, -4.7f, 20.9f, -12.3f)
                reflectiveCurveToRelative(4.1f, -16.8f, -0.5f, -24.3f)
                lineToRelative(-88f, -144f)
                close()
                moveTo(144f, 128f)
                lineToRelative(0f, 160f)
                curveToRelative(0f, 61.9f, 50.1f, 112f, 112f, 112f)
                lineToRelative(192f, 0f)
                lineToRelative(0f, 16f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                lineTo(64f, 480f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineTo(0f, 192f)
                curveToRelative(0f, -35.3f, 28.7f, -64f, 64f, -64f)
                lineToRelative(80f, 0f)
                close()
                moveTo(52f, 196f)
                lineToRelative(0f, 24f)
                curveToRelative(0f, 8.8f, 7.2f, 16f, 16f, 16f)
                lineToRelative(24f, 0f)
                curveToRelative(8.8f, 0f, 16f, -7.2f, 16f, -16f)
                lineToRelative(0f, -24f)
                curveToRelative(0f, -8.8f, -7.2f, -16f, -16f, -16f)
                lineToRelative(-24f, 0f)
                curveToRelative(-8.8f, 0f, -16f, 7.2f, -16f, 16f)
                close()
                moveToRelative(16f, 80f)
                curveToRelative(-8.8f, 0f, -16f, 7.2f, -16f, 16f)
                lineToRelative(0f, 24f)
                curveToRelative(0f, 8.8f, 7.2f, 16f, 16f, 16f)
                lineToRelative(24f, 0f)
                curveToRelative(8.8f, 0f, 16f, -7.2f, 16f, -16f)
                lineToRelative(0f, -24f)
                curveToRelative(0f, -8.8f, -7.2f, -16f, -16f, -16f)
                lineToRelative(-24f, 0f)
                close()
                moveToRelative(0f, 96f)
                curveToRelative(-8.8f, 0f, -16f, 7.2f, -16f, 16f)
                lineToRelative(0f, 24f)
                curveToRelative(0f, 8.8f, 7.2f, 16f, 16f, 16f)
                lineToRelative(24f, 0f)
                curveToRelative(8.8f, 0f, 16f, -7.2f, 16f, -16f)
                lineToRelative(0f, -24f)
                curveToRelative(0f, -8.8f, -7.2f, -16f, -16f, -16f)
                lineToRelative(-24f, 0f)
                close()
            }
        }.build()
        return _PhotoVideo!!
    }

@Suppress("ObjectPropertyName")
private var _PhotoVideo: ImageVector? = null
