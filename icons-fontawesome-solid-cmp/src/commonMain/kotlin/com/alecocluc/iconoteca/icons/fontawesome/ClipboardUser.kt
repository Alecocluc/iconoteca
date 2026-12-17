package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.ClipboardUser: ImageVector
    get() {
        if (_ClipboardUser != null) {
            return _ClipboardUser!!
        }
        _ClipboardUser = ImageVector.Builder(
            name = "ClipboardUser",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(311.4f, 32f)
                lineToRelative(8.6f, 0f)
                curveToRelative(35.3f, 0f, 64f, 28.7f, 64f, 64f)
                lineToRelative(0f, 352f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                lineTo(64f, 512f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineTo(0f, 96f)
                curveTo(0f, 60.7f, 28.7f, 32f, 64f, 32f)
                lineToRelative(8.6f, 0f)
                curveTo(83.6f, 12.9f, 104.3f, 0f, 128f, 0f)
                lineTo(256f, 0f)
                curveToRelative(23.7f, 0f, 44.4f, 12.9f, 55.4f, 32f)
                close()
                moveTo(248f, 112f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveToRelative(-10.7f, -24f, -24f, -24f)
                lineTo(136f, 64f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                reflectiveCurveToRelative(10.7f, 24f, 24f, 24f)
                lineToRelative(112f, 0f)
                close()
                moveTo(192f, 344f)
                arcToRelative(56f, 56f, 0f, true, false, 0f, -112f)
                arcToRelative(56f, 56f, 0f, true, false, 0f, 112f)
                close()
                moveTo(98.3f, 413f)
                curveToRelative(-12.9f, 15.6f, 2.2f, 35f, 22.4f, 35f)
                lineToRelative(142.5f, 0f)
                curveToRelative(20.2f, 0f, 35.3f, -19.4f, 22.4f, -35f)
                curveToRelative(-14.7f, -17.7f, -36.9f, -29f, -61.7f, -29f)
                lineToRelative(-64f, 0f)
                curveToRelative(-24.8f, 0f, -47f, 11.3f, -61.7f, 29f)
                close()
            }
        }.build()
        return _ClipboardUser!!
    }

@Suppress("ObjectPropertyName")
private var _ClipboardUser: ImageVector? = null
