package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.HospitalUser: ImageVector
    get() {
        if (_HospitalUser != null) {
            return _HospitalUser!!
        }
        _HospitalUser = ImageVector.Builder(
            name = "HospitalUser",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64f, 64f)
                curveTo(64f, 28.7f, 92.7f, 0f, 128f, 0f)
                lineTo(384f, 0f)
                curveToRelative(35.3f, 0f, 64f, 28.7f, 64f, 64f)
                lineToRelative(0f, 121.3f)
                curveToRelative(-46.9f, 19f, -80f, 65f, -80f, 118.7f)
                curveToRelative(0f, 27.7f, 8.8f, 53.4f, 23.8f, 74.4f)
                curveToRelative(-51.5f, 21f, -87.8f, 71.6f, -87.8f, 130.7f)
                curveToRelative(0f, 1f, 0f, 1.9f, 0f, 2.9f)
                lineToRelative(-176f, 0f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineTo(64f, 64f)
                close()
                moveTo(208f, 400f)
                lineToRelative(0f, 64f)
                lineToRelative(53.4f, 0f)
                curveToRelative(7.2f, -29.4f, 21.3f, -56.1f, 40.4f, -78.3f)
                curveToRelative(-6.1f, -19.5f, -24.3f, -33.7f, -45.8f, -33.7f)
                curveToRelative(-26.5f, 0f, -48f, 21.5f, -48f, 48f)
                close()
                moveTo(248f, 88f)
                curveToRelative(-8.8f, 0f, -16f, 7.2f, -16f, 16f)
                lineToRelative(0f, 32f)
                lineToRelative(-32f, 0f)
                curveToRelative(-8.8f, 0f, -16f, 7.2f, -16f, 16f)
                lineToRelative(0f, 16f)
                curveToRelative(0f, 8.8f, 7.2f, 16f, 16f, 16f)
                lineToRelative(32f, 0f)
                lineToRelative(0f, 32f)
                curveToRelative(0f, 8.8f, 7.2f, 16f, 16f, 16f)
                lineToRelative(16f, 0f)
                curveToRelative(8.8f, 0f, 16f, -7.2f, 16f, -16f)
                lineToRelative(0f, -32f)
                lineToRelative(32f, 0f)
                curveToRelative(8.8f, 0f, 16f, -7.2f, 16f, -16f)
                lineToRelative(0f, -16f)
                curveToRelative(0f, -8.8f, -7.2f, -16f, -16f, -16f)
                lineToRelative(-32f, 0f)
                lineToRelative(0f, -32f)
                curveToRelative(0f, -8.8f, -7.2f, -16f, -16f, -16f)
                lineToRelative(-16f, 0f)
                close()
                moveTo(416f, 304f)
                arcToRelative(80f, 80f, 0f, true, true, 160f, 0f)
                arcToRelative(80f, 80f, 0f, true, true, -160f, 0f)
                close()
                moveTo(352f, 512f)
                curveToRelative(0f, -53f, 43f, -96f, 96f, -96f)
                lineToRelative(96f, 0f)
                curveToRelative(53f, 0f, 96f, 43f, 96f, 96f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                lineToRelative(-224f, 0f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                close()
            }
        }.build()
        return _HospitalUser!!
    }

@Suppress("ObjectPropertyName")
private var _HospitalUser: ImageVector? = null
