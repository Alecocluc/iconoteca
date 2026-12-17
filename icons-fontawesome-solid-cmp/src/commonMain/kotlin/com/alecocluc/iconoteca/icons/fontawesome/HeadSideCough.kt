package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.HeadSideCough: ImageVector
    get() {
        if (_HeadSideCough != null) {
            return _HeadSideCough!!
        }
        _HeadSideCough = ImageVector.Builder(
            name = "HeadSideCough",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(96f, 512f)
                lineToRelative(64f, 0f)
                curveToRelative(53f, 0f, 96f, -43f, 96f, -96f)
                lineToRelative(0f, -80f)
                curveToRelative(0f, -8.8f, 7.2f, -16f, 16f, -16f)
                lineToRelative(1f, 0f)
                curveToRelative(26f, 0f, 47f, -21f, 47f, -47f)
                curveToRelative(0f, -11f, -3.9f, -21.6f, -10.9f, -30.1f)
                lineTo(273.3f, 200f)
                curveTo(271.4f, 197.6f, 270.1f, 194.7f, 269.7f, 191.7f)
                curveTo(254f, 83.3f, 160.7f, 0f, 48f, 0f)
                curveTo(40.4f, 0f, 32.9f, 0.4f, 25.4f, 1.1f)
                curveTo(10.5f, 2.6f, 0f, 15.9f, 0f, 30.9f)
                lineTo(0f, 480f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                lineToRelative(64f, 0f)
                close()
                moveToRelative(16f, -320f)
                arcToRelative(32f, 32f, 0f, true, true, 64f, 0f)
                arcToRelative(32f, 32f, 0f, true, true, -64f, 0f)
                close()
                moveToRelative(63.1f, 237.2f)
                lineToRelative(-41.5f, -3.5f)
                curveToRelative(-12.2f, -1f, -21.6f, -11.2f, -21.6f, -23.4f)
                curveToRelative(0f, -10.8f, 7.3f, -20.2f, 17.8f, -22.8f)
                lineToRelative(40.4f, -10.1f)
                curveToRelative(19.2f, -4.8f, 37.8f, 9.7f, 37.8f, 29.5f)
                curveToRelative(0f, 17.8f, -15.2f, 31.8f, -32.9f, 30.3f)
                close()
                moveTo(480f, 312f)
                arcToRelative(24f, 24f, 0f, true, false, 0f, -48f)
                arcToRelative(24f, 24f, 0f, true, false, 0f, 48f)
                close()
                moveToRelative(-40f, 24f)
                arcToRelative(24f, 24f, 0f, true, false, -48f, 0f)
                arcToRelative(24f, 24f, 0f, true, false, 48f, 0f)
                close()
                moveToRelative(-64f, 48f)
                arcToRelative(24f, 24f, 0f, true, false, -48f, 0f)
                arcToRelative(24f, 24f, 0f, true, false, 48f, 0f)
                close()
                moveToRelative(128f, 0f)
                arcToRelative(24f, 24f, 0f, true, false, -48f, 0f)
                arcToRelative(24f, 24f, 0f, true, false, 48f, 0f)
                close()
                moveTo(480f, 504f)
                arcToRelative(24f, 24f, 0f, true, false, 0f, -48f)
                arcToRelative(24f, 24f, 0f, true, false, 0f, 48f)
                close()
                moveToRelative(-40f, -72f)
                arcToRelative(24f, 24f, 0f, true, false, -48f, 0f)
                arcToRelative(24f, 24f, 0f, true, false, 48f, 0f)
                close()
            }
        }.build()
        return _HeadSideCough!!
    }

@Suppress("ObjectPropertyName")
private var _HeadSideCough: ImageVector? = null
