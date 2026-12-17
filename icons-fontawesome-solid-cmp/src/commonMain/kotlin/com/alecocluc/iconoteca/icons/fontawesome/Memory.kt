package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Memory: ImageVector
    get() {
        if (_Memory != null) {
            return _Memory!!
        }
        _Memory = ImageVector.Builder(
            name = "Memory",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64f, 64f)
                curveTo(28.7f, 64f, 0f, 92.7f, 0f, 128f)
                lineToRelative(0f, 7.4f)
                curveTo(0f, 142.2f, 4.4f, 148f, 10.1f, 151.7f)
                curveTo(23.3f, 160.3f, 32f, 175.1f, 32f, 192f)
                reflectiveCurveToRelative(-8.7f, 31.7f, -21.9f, 40.3f)
                curveTo(4.4f, 236f, 0f, 241.8f, 0f, 248.6f)
                lineToRelative(0f, 55.4f)
                lineToRelative(512f, 0f)
                lineToRelative(0f, -55.4f)
                curveToRelative(0f, -6.8f, -4.4f, -12.6f, -10.1f, -16.3f)
                curveToRelative(-13.2f, -8.6f, -21.9f, -23.4f, -21.9f, -40.3f)
                reflectiveCurveToRelative(8.7f, -31.7f, 21.9f, -40.3f)
                curveToRelative(5.7f, -3.7f, 10.1f, -9.5f, 10.1f, -16.3f)
                lineToRelative(0f, -7.4f)
                curveToRelative(0f, -35.3f, -28.7f, -64f, -64f, -64f)
                lineTo(64f, 64f)
                close()
                moveTo(512f, 416f)
                lineToRelative(0f, -64f)
                lineToRelative(-512f, 0f)
                lineToRelative(0f, 64f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                lineToRelative(64f, 0f)
                lineToRelative(0f, -24f)
                curveToRelative(0f, -13.3f, 10.7f, -24f, 24f, -24f)
                reflectiveCurveToRelative(24f, 10.7f, 24f, 24f)
                lineToRelative(0f, 24f)
                lineToRelative(88f, 0f)
                lineToRelative(0f, -24f)
                curveToRelative(0f, -13.3f, 10.7f, -24f, 24f, -24f)
                reflectiveCurveToRelative(24f, 10.7f, 24f, 24f)
                lineToRelative(0f, 24f)
                lineToRelative(88f, 0f)
                lineToRelative(0f, -24f)
                curveToRelative(0f, -13.3f, 10.7f, -24f, 24f, -24f)
                reflectiveCurveToRelative(24f, 10.7f, 24f, 24f)
                lineToRelative(0f, 24f)
                lineToRelative(64f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                close()
                moveTo(160f, 160f)
                lineToRelative(0f, 64f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -64f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                reflectiveCurveToRelative(32f, 14.3f, 32f, 32f)
                close()
                moveToRelative(128f, 0f)
                lineToRelative(0f, 64f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -64f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                reflectiveCurveToRelative(32f, 14.3f, 32f, 32f)
                close()
                moveToRelative(128f, 0f)
                lineToRelative(0f, 64f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -64f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                reflectiveCurveToRelative(32f, 14.3f, 32f, 32f)
                close()
            }
        }.build()
        return _Memory!!
    }

@Suppress("ObjectPropertyName")
private var _Memory: ImageVector? = null
