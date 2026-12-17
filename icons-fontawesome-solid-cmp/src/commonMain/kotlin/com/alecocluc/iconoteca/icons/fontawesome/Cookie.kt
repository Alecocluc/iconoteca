package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Cookie: ImageVector
    get() {
        if (_Cookie != null) {
            return _Cookie!!
        }
        _Cookie = ImageVector.Builder(
            name = "Cookie",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(247.2f, 17f)
                curveToRelative(-22.1f, -3.1f, -44.6f, 0.9f, -64.4f, 11.4f)
                lineToRelative(-74f, 39.5f)
                curveTo(89.1f, 78.4f, 73.2f, 94.9f, 63.4f, 115f)
                lineTo(26.7f, 190.6f)
                curveToRelative(-9.8f, 20.1f, -13f, 42.9f, -9.1f, 64.9f)
                lineToRelative(14.5f, 82.8f)
                curveToRelative(3.9f, 22.1f, 14.6f, 42.3f, 30.7f, 57.9f)
                lineToRelative(60.3f, 58.4f)
                curveToRelative(16.1f, 15.6f, 36.6f, 25.6f, 58.7f, 28.7f)
                lineToRelative(83f, 11.7f)
                curveToRelative(22.1f, 3.1f, 44.6f, -0.9f, 64.4f, -11.4f)
                lineToRelative(74f, -39.5f)
                curveToRelative(19.7f, -10.5f, 35.6f, -27f, 45.4f, -47.2f)
                lineToRelative(36.7f, -75.5f)
                curveToRelative(9.8f, -20.1f, 13f, -42.9f, 9.1f, -64.9f)
                lineToRelative(-14.6f, -82.8f)
                curveToRelative(-3.9f, -22.1f, -14.6f, -42.3f, -30.7f, -57.9f)
                lineTo(388.9f, 57.5f)
                curveToRelative(-16.1f, -15.6f, -36.6f, -25.6f, -58.7f, -28.7f)
                lineTo(247.2f, 17f)
                close()
                moveTo(208f, 144f)
                arcToRelative(32f, 32f, 0f, true, true, 0f, 64f)
                arcToRelative(32f, 32f, 0f, true, true, 0f, -64f)
                close()
                moveTo(144f, 336f)
                arcToRelative(32f, 32f, 0f, true, true, 64f, 0f)
                arcToRelative(32f, 32f, 0f, true, true, -64f, 0f)
                close()
                moveToRelative(224f, -64f)
                arcToRelative(32f, 32f, 0f, true, true, 0f, 64f)
                arcToRelative(32f, 32f, 0f, true, true, 0f, -64f)
                close()
            }
        }.build()
        return _Cookie!!
    }

@Suppress("ObjectPropertyName")
private var _Cookie: ImageVector? = null
