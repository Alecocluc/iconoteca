package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.JarWheat: ImageVector
    get() {
        if (_JarWheat != null) {
            return _JarWheat!!
        }
        _JarWheat = ImageVector.Builder(
            name = "JarWheat",
            defaultWidth = 320.dp,
            defaultHeight = 512.dp,
            viewportWidth = 320f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(32f, -8f)
                curveToRelative(0f, -13.3f, 10.7f, -24f, 24f, -24f)
                lineToRelative(208f, 0f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                reflectiveCurveToRelative(-10.7f, 24f, -24f, 24f)
                lineTo(56f, 16f)
                curveTo(42.7f, 16f, 32f, 5.3f, 32f, -8f)
                close()
                moveTo(0f, 128f)
                curveTo(0f, 92.7f, 28.7f, 64f, 64f, 64f)
                lineToRelative(192f, 0f)
                curveToRelative(35.3f, 0f, 64f, 28.7f, 64f, 64f)
                lineToRelative(0f, 320f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                lineTo(64f, 512f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineTo(0f, 128f)
                close()
                moveToRelative(112f, 32f)
                lineToRelative(-42.2f, 0f)
                curveToRelative(-3.2f, 0f, -5.8f, 2.6f, -5.8f, 5.8f)
                curveToRelative(0f, 32.1f, 26f, 58.2f, 58.2f, 58.2f)
                lineToRelative(75.6f, 0f)
                curveToRelative(32.1f, 0f, 58.2f, -26f, 58.2f, -58.2f)
                curveToRelative(0f, -3.2f, -2.6f, -5.8f, -5.8f, -5.8f)
                lineTo(208f, 160f)
                curveToRelative(-19.1f, 0f, -36.3f, 8.4f, -48f, 21.7f)
                curveToRelative(-11.7f, -13.3f, -28.9f, -21.7f, -48f, -21.7f)
                close()
                moveToRelative(48f, 117.7f)
                curveToRelative(-11.7f, -13.3f, -28.9f, -21.7f, -48f, -21.7f)
                lineToRelative(-42.2f, 0f)
                curveToRelative(-3.2f, 0f, -5.8f, 2.6f, -5.8f, 5.8f)
                curveToRelative(0f, 32.1f, 26f, 58.2f, 58.2f, 58.2f)
                lineToRelative(75.6f, 0f)
                curveToRelative(32.1f, 0f, 58.2f, -26f, 58.2f, -58.2f)
                curveToRelative(0f, -3.2f, -2.6f, -5.8f, -5.8f, -5.8f)
                lineTo(208f, 256f)
                curveToRelative(-19.1f, 0f, -36.3f, 8.4f, -48f, 21.7f)
                close()
                moveTo(112f, 352f)
                lineToRelative(-42.2f, 0f)
                curveToRelative(-3.2f, 0f, -5.8f, 2.6f, -5.8f, 5.8f)
                curveToRelative(0f, 32.1f, 26f, 58.2f, 58.2f, 58.2f)
                lineToRelative(21.8f, 0f)
                lineToRelative(0f, 32f)
                curveToRelative(0f, 8.8f, 7.2f, 16f, 16f, 16f)
                reflectiveCurveToRelative(16f, -7.2f, 16f, -16f)
                lineToRelative(0f, -32f)
                lineToRelative(21.8f, 0f)
                curveToRelative(32.1f, 0f, 58.2f, -26f, 58.2f, -58.2f)
                curveToRelative(0f, -3.2f, -2.6f, -5.8f, -5.8f, -5.8f)
                lineTo(208f, 352f)
                curveToRelative(-19.1f, 0f, -36.3f, 8.4f, -48f, 21.7f)
                curveToRelative(-11.7f, -13.3f, -28.9f, -21.7f, -48f, -21.7f)
                close()
            }
        }.build()
        return _JarWheat!!
    }

@Suppress("ObjectPropertyName")
private var _JarWheat: ImageVector? = null
