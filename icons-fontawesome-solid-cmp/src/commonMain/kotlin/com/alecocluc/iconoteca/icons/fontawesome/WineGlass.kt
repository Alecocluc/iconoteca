package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.WineGlass: ImageVector
    get() {
        if (_WineGlass != null) {
            return _WineGlass!!
        }
        _WineGlass = ImageVector.Builder(
            name = "WineGlass",
            defaultWidth = 320.dp,
            defaultHeight = 512.dp,
            viewportWidth = 320f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(32.6f, 25.7f)
                curveTo(35.6f, 10.8f, 48.7f, 0f, 64f, 0f)
                lineTo(256f, 0f)
                curveToRelative(15.3f, 0f, 28.4f, 10.8f, 31.4f, 25.7f)
                lineTo(316.8f, 173f)
                curveToRelative(2.1f, 10.5f, 3.2f, 21.2f, 3.2f, 32f)
                lineToRelative(0f, 3f)
                curveToRelative(0f, 77.4f, -55f, 142f, -128f, 156.8f)
                lineToRelative(0f, 115.2f)
                lineToRelative(64f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineTo(64f, 544f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                reflectiveCurveToRelative(14.3f, -32f, 32f, -32f)
                lineToRelative(64f, 0f)
                lineToRelative(0f, -115.2f)
                curveTo(55f, 350f, 0f, 285.4f, 0f, 208f)
                lineToRelative(0f, -3f)
                curveToRelative(0f, -10.7f, 1.1f, -21.4f, 3.2f, -32f)
                lineTo(32.6f, 25.7f)
                close()
                moveTo(77.4f, 128f)
                lineToRelative(165.1f, 0f)
                lineToRelative(-12.8f, -64f)
                lineToRelative(-139.5f, 0f)
                lineToRelative(-12.8f, 64f)
                close()
            }
        }.build()
        return _WineGlass!!
    }

@Suppress("ObjectPropertyName")
private var _WineGlass: ImageVector? = null
