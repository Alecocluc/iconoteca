package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Cross: ImageVector
    get() {
        if (_Cross != null) {
            return _Cross!!
        }
        _Cross = ImageVector.Builder(
            name = "Cross",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(176f, 0f)
                curveToRelative(-26.5f, 0f, -48f, 21.5f, -48f, 48f)
                lineToRelative(0f, 80f)
                lineToRelative(-80f, 0f)
                curveToRelative(-26.5f, 0f, -48f, 21.5f, -48f, 48f)
                lineToRelative(0f, 32f)
                curveToRelative(0f, 26.5f, 21.5f, 48f, 48f, 48f)
                lineToRelative(80f, 0f)
                lineToRelative(0f, 208f)
                curveToRelative(0f, 26.5f, 21.5f, 48f, 48f, 48f)
                lineToRelative(32f, 0f)
                curveToRelative(26.5f, 0f, 48f, -21.5f, 48f, -48f)
                lineToRelative(0f, -208f)
                lineToRelative(80f, 0f)
                curveToRelative(26.5f, 0f, 48f, -21.5f, 48f, -48f)
                lineToRelative(0f, -32f)
                curveToRelative(0f, -26.5f, -21.5f, -48f, -48f, -48f)
                lineToRelative(-80f, 0f)
                lineToRelative(0f, -80f)
                curveToRelative(0f, -26.5f, -21.5f, -48f, -48f, -48f)
                lineTo(176f, 0f)
                close()
            }
        }.build()
        return _Cross!!
    }

@Suppress("ObjectPropertyName")
private var _Cross: ImageVector? = null
