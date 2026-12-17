package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Automobile: ImageVector
    get() {
        if (_Automobile != null) {
            return _Automobile!!
        }
        _Automobile = ImageVector.Builder(
            name = "Automobile",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(135.2f, 117.4f)
                lineToRelative(-26.1f, 74.6f)
                lineToRelative(293.8f, 0f)
                lineToRelative(-26.1f, -74.6f)
                curveTo(372.3f, 104.6f, 360.2f, 96f, 346.6f, 96f)
                lineTo(165.4f, 96f)
                curveToRelative(-13.6f, 0f, -25.7f, 8.6f, -30.2f, 21.4f)
                close()
                moveTo(39.6f, 196.8f)
                lineTo(74.8f, 96.3f)
                curveTo(88.3f, 57.8f, 124.6f, 32f, 165.4f, 32f)
                lineToRelative(181.2f, 0f)
                curveToRelative(40.8f, 0f, 77.1f, 25.8f, 90.6f, 64.3f)
                lineToRelative(35.2f, 100.5f)
                curveToRelative(23.2f, 9.6f, 39.6f, 32.5f, 39.6f, 59.2f)
                lineToRelative(0f, 192f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                lineToRelative(-32f, 0f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -32f)
                lineToRelative(-320f, 0f)
                lineToRelative(0f, 32f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                lineToRelative(-32f, 0f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                lineTo(0f, 256f)
                curveToRelative(0f, -26.7f, 16.4f, -49.6f, 39.6f, -59.2f)
                close()
                moveTo(128f, 304f)
                arcToRelative(32f, 32f, 0f, true, false, -64f, 0f)
                arcToRelative(32f, 32f, 0f, true, false, 64f, 0f)
                close()
                moveToRelative(288f, 32f)
                arcToRelative(32f, 32f, 0f, true, false, 0f, -64f)
                arcToRelative(32f, 32f, 0f, true, false, 0f, 64f)
                close()
            }
        }.build()
        return _Automobile!!
    }

@Suppress("ObjectPropertyName")
private var _Automobile: ImageVector? = null
