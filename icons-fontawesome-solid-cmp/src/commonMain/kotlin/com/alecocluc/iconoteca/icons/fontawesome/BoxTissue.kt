package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.BoxTissue: ImageVector
    get() {
        if (_BoxTissue != null) {
            return _BoxTissue!!
        }
        _BoxTissue = ImageVector.Builder(
            name = "BoxTissue",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(103.9f, 32f)
                lineToRelative(161f, 0f)
                curveToRelative(13.8f, 0f, 26f, 8.8f, 30.4f, 21.9f)
                lineToRelative(17.4f, 52.2f)
                curveToRelative(4.4f, 13.1f, 16.6f, 21.9f, 30.4f, 21.9f)
                lineToRelative(60.5f, 0f)
                curveToRelative(21.8f, 0f, 37.3f, 21.4f, 30.4f, 42.1f)
                lineTo(384f, 320f)
                lineTo(128f, 320f)
                lineTo(72.7f, 70.9f)
                curveTo(68.2f, 51f, 83.4f, 32f, 103.9f, 32f)
                close()
                moveTo(48f, 256f)
                lineToRelative(16.6f, 0f)
                lineToRelative(16.5f, 74.4f)
                curveTo(86f, 352.4f, 105.5f, 368f, 128f, 368f)
                lineToRelative(256f, 0f)
                curveToRelative(20.7f, 0f, 39f, -13.2f, 45.5f, -32.8f)
                lineToRelative(26.4f, -79.2f)
                lineToRelative(8.1f, 0f)
                curveToRelative(26.5f, 0f, 48f, 21.5f, 48f, 48f)
                lineToRelative(0f, 128f)
                curveToRelative(0f, 26.5f, -21.5f, 48f, -48f, 48f)
                lineTo(48f, 480f)
                curveToRelative(-26.5f, 0f, -48f, -21.5f, -48f, -48f)
                lineTo(0f, 304f)
                curveToRelative(0f, -26.5f, 21.5f, -48f, 48f, -48f)
                close()
            }
        }.build()
        return _BoxTissue!!
    }

@Suppress("ObjectPropertyName")
private var _BoxTissue: ImageVector? = null
