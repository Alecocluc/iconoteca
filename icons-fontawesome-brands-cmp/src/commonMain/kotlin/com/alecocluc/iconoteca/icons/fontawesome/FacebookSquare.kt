package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.FacebookSquare: ImageVector
    get() {
        if (_FacebookSquare != null) {
            return _FacebookSquare!!
        }
        _FacebookSquare = ImageVector.Builder(
            name = "FacebookSquare",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64f, 32f)
                curveTo(28.7f, 32f, 0f, 60.7f, 0f, 96f)
                lineTo(0f, 416f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(98.2f, 0f)
                lineToRelative(0f, -145.8f)
                lineToRelative(-52.8f, 0f)
                lineToRelative(0f, -78.2f)
                lineToRelative(52.8f, 0f)
                lineToRelative(0f, -33.7f)
                curveToRelative(0f, -87.1f, 39.4f, -127.5f, 125f, -127.5f)
                curveToRelative(16.2f, 0f, 44.2f, 3.2f, 55.7f, 6.4f)
                lineToRelative(0f, 70.8f)
                curveToRelative(-6f, -0.6f, -16.5f, -1f, -29.6f, -1f)
                curveToRelative(-42f, 0f, -58.2f, 15.9f, -58.2f, 57.2f)
                lineToRelative(0f, 27.8f)
                lineToRelative(83.6f, 0f)
                lineToRelative(-14.4f, 78.2f)
                lineToRelative(-69.3f, 0f)
                lineToRelative(0f, 145.8f)
                lineToRelative(129f, 0f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -320f)
                curveToRelative(0f, -35.3f, -28.7f, -64f, -64f, -64f)
                lineTo(64f, 32f)
                close()
            }
        }.build()
        return _FacebookSquare!!
    }

@Suppress("ObjectPropertyName")
private var _FacebookSquare: ImageVector? = null
