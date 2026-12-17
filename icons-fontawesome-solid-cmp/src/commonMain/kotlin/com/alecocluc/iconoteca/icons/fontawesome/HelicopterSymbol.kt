package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.HelicopterSymbol: ImageVector
    get() {
        if (_HelicopterSymbol != null) {
            return _HelicopterSymbol!!
        }
        _HelicopterSymbol = ImageVector.Builder(
            name = "HelicopterSymbol",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(445.4f, 224f)
                lineToRelative(64.7f, 0f)
                curveTo(495.6f, 108.2f, 403.8f, 16.4f, 288f, 2f)
                lineToRelative(0f, 64.7f)
                curveTo(368.4f, 80.1f, 431.9f, 143.6f, 445.4f, 224f)
                close()
                moveTo(510f, 288f)
                lineToRelative(-64.7f, 0f)
                curveTo(431.9f, 368.4f, 368.4f, 431.9f, 288f, 445.3f)
                lineToRelative(0f, 64.7f)
                curveToRelative(115.8f, -14.4f, 207.6f, -106.2f, 222f, -222f)
                close()
                moveTo(2f, 288f)
                curveTo(16.4f, 403.8f, 108.2f, 495.6f, 224f, 510f)
                lineToRelative(0f, -64.7f)
                curveTo(143.6f, 431.9f, 80.2f, 368.4f, 66.7f, 288f)
                lineTo(2f, 288f)
                close()
                moveToRelative(0f, -64f)
                lineToRelative(64.7f, 0f)
                curveTo(80.2f, 143.6f, 143.6f, 80.1f, 224f, 66.7f)
                lineTo(224f, 2f)
                curveTo(108.2f, 16.4f, 16.4f, 108.2f, 2f, 224f)
                close()
                moveToRelative(206f, -64f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                reflectiveCurveToRelative(-32f, 14.3f, -32f, 32f)
                lineToRelative(0f, 192f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -64f)
                lineToRelative(96f, 0f)
                lineToRelative(0f, 64f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -192f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                reflectiveCurveToRelative(-32f, 14.3f, -32f, 32f)
                lineToRelative(0f, 64f)
                lineToRelative(-96f, 0f)
                lineToRelative(0f, -64f)
                close()
            }
        }.build()
        return _HelicopterSymbol!!
    }

@Suppress("ObjectPropertyName")
private var _HelicopterSymbol: ImageVector? = null
