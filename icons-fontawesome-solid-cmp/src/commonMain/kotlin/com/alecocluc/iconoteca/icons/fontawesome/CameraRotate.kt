package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.CameraRotate: ImageVector
    get() {
        if (_CameraRotate != null) {
            return _CameraRotate!!
        }
        _CameraRotate = ImageVector.Builder(
            name = "CameraRotate",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(138.7f, 96f)
                lineToRelative(10.4f, -31.2f)
                curveTo(155.6f, 45.2f, 173.9f, 32f, 194.6f, 32f)
                lineToRelative(122.8f, 0f)
                curveToRelative(20.7f, 0f, 39f, 13.2f, 45.5f, 32.8f)
                lineTo(373.3f, 96f)
                lineTo(448f, 96f)
                curveToRelative(35.3f, 0f, 64f, 28.7f, 64f, 64f)
                lineToRelative(0f, 256f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                lineTo(64f, 480f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineTo(0f, 160f)
                curveToRelative(0f, -35.3f, 28.7f, -64f, 64f, -64f)
                lineToRelative(74.7f, 0f)
                close()
                moveTo(96f, 305.9f)
                curveToRelative(0f, 3.9f, 1.4f, 7.7f, 4f, 10.6f)
                lineToRelative(48f, 54f)
                curveToRelative(6.4f, 7.2f, 17.6f, 7.2f, 23.9f, 0f)
                lineToRelative(48f, -54f)
                curveToRelative(2.6f, -2.9f, 4f, -6.7f, 4f, -10.6f)
                lineToRelative(0f, -1.9f)
                curveToRelative(0f, -8.8f, -7.2f, -16f, -16f, -16f)
                lineToRelative(-24f, 0f)
                curveToRelative(0f, -39.8f, 32.2f, -72f, 72f, -72f)
                curveToRelative(4.4f, 0f, 8.7f, 0.4f, 12.9f, 1.2f)
                lineToRelative(34.9f, -39.3f)
                curveToRelative(-14.6f, -6.4f, -30.8f, -9.9f, -47.8f, -9.9f)
                curveToRelative(-66.3f, 0f, -120f, 53.7f, -120f, 120f)
                lineToRelative(-24f, 0f)
                curveToRelative(-8.8f, 0f, -16f, 7.2f, -16f, 16f)
                lineToRelative(0f, 1.9f)
                close()
                moveToRelative(196f, -46.5f)
                curveToRelative(-2.6f, 2.9f, -4f, 6.7f, -4f, 10.6f)
                lineToRelative(0f, 1.9f)
                curveToRelative(0f, 8.8f, 7.2f, 16f, 16f, 16f)
                lineToRelative(24f, 0f)
                curveToRelative(0f, 39.8f, -32.2f, 72f, -72f, 72f)
                curveToRelative(-4.4f, 0f, -8.7f, -0.4f, -12.9f, -1.2f)
                lineToRelative(-34.9f, 39.3f)
                curveToRelative(14.7f, 6.4f, 30.8f, 9.9f, 47.8f, 9.9f)
                curveToRelative(66.3f, 0f, 120f, -53.7f, 120f, -120f)
                lineToRelative(24f, 0f)
                curveToRelative(8.8f, 0f, 16f, -7.2f, 16f, -16f)
                lineToRelative(0f, -1.9f)
                curveToRelative(0f, -3.9f, -1.4f, -7.7f, -4f, -10.6f)
                lineToRelative(-48f, -54f)
                curveToRelative(-6.4f, -7.2f, -17.6f, -7.2f, -23.9f, 0f)
                lineToRelative(-48f, 54f)
                close()
            }
        }.build()
        return _CameraRotate!!
    }

@Suppress("ObjectPropertyName")
private var _CameraRotate: ImageVector? = null
