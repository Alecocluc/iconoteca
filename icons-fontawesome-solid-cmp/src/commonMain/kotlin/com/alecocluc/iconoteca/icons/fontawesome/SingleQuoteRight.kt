package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.SingleQuoteRight: ImageVector
    get() {
        if (_SingleQuoteRight != null) {
            return _SingleQuoteRight!!
        }
        _SingleQuoteRight = ImageVector.Builder(
            name = "SingleQuoteRight",
            defaultWidth = 192.dp,
            defaultHeight = 512.dp,
            viewportWidth = 192f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64f, 416f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                reflectiveCurveToRelative(14.3f, -32f, 32f, -32f)
                lineToRelative(8f, 0f)
                curveToRelative(30.9f, 0f, 56f, -25.1f, 56f, -56f)
                lineToRelative(0f, -8f)
                lineToRelative(-64f, 0f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineToRelative(0f, -64f)
                curveToRelative(0f, -35.3f, 28.7f, -64f, 64f, -64f)
                lineToRelative(64f, 0f)
                curveToRelative(35.3f, 0f, 64f, 28.7f, 64f, 64f)
                lineToRelative(0f, 136f)
                curveToRelative(0f, 66.3f, -53.7f, 120f, -120f, 120f)
                lineToRelative(-8f, 0f)
                close()
            }
        }.build()
        return _SingleQuoteRight!!
    }

@Suppress("ObjectPropertyName")
private var _SingleQuoteRight: ImageVector? = null
