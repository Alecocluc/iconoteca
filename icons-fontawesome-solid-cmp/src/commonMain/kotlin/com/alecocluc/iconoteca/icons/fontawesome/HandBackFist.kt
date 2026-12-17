package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.HandBackFist: ImageVector
    get() {
        if (_HandBackFist != null) {
            return _HandBackFist!!
        }
        _HandBackFist = ImageVector.Builder(
            name = "HandBackFist",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.4f, 253.6f)
                curveTo(2.6f, 245.9f, 0f, 237.1f, 0f, 228f)
                lineToRelative(0f, -36f)
                curveToRelative(0f, -26.5f, 21.5f, -48f, 48f, -48f)
                lineToRelative(16f, 0f)
                lineToRelative(0f, -80f)
                curveToRelative(0f, -26.5f, 21.5f, -48f, 48f, -48f)
                curveToRelative(17.3f, 0f, 32.4f, 9.1f, 40.9f, 22.8f)
                curveToRelative(4.3f, -22.1f, 23.8f, -38.8f, 47.1f, -38.8f)
                curveToRelative(23.4f, 0f, 42.9f, 16.8f, 47.1f, 38.9f)
                curveToRelative(7.3f, -4.4f, 15.8f, -6.9f, 24.9f, -6.9f)
                curveToRelative(22.1f, 0f, 40.8f, 15f, 46.3f, 35.4f)
                curveToRelative(5.5f, -2.2f, 11.4f, -3.4f, 17.7f, -3.4f)
                curveToRelative(26.5f, 0f, 48f, 21.5f, 48f, 48f)
                lineToRelative(0f, 96.9f)
                curveToRelative(0f, 9.9f, -2.3f, 19.7f, -6.8f, 28.6f)
                lineToRelative(-39.6f, 79.1f)
                curveToRelative(-10.8f, 21.7f, -33f, 35.4f, -57.2f, 35.4f)
                lineTo(96f, 352f)
                curveToRelative(-16.5f, 0f, -31.8f, -8.4f, -40.6f, -22.4f)
                lineToRelative(-48f, -76f)
                close()
                moveTo(32f, 480f)
                lineToRelative(0f, -48f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                lineToRelative(256f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                lineToRelative(0f, 48f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                lineTo(64f, 512f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                close()
            }
        }.build()
        return _HandBackFist!!
    }

@Suppress("ObjectPropertyName")
private var _HandBackFist: ImageVector? = null
