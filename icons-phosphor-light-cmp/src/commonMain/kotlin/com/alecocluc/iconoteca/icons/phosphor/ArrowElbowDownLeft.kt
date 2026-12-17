package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ArrowElbowDownLeft: ImageVector
    get() {
        if (_ArrowElbowDownLeft != null) {
            return _ArrowElbowDownLeft!!
        }
        _ArrowElbowDownLeft = ImageVector.Builder(
            name = "ArrowElbowDownLeft",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(198f, 32f)
                verticalLineTo(176f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(62.49f)
                lineToRelative(37.75f, 37.76f)
                arcToRelative(6f, 6f, 0f, true, true, -8.48f, 8.48f)
                lineToRelative(-48f, -48f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -8.48f)
                lineToRelative(48f, -48f)
                arcToRelative(6f, 6f, 0f, true, true, 8.48f, 8.48f)
                lineTo(62.49f, 170f)
                horizontalLineTo(186f)
                verticalLineTo(32f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                close()
            }
        }.build()
        return _ArrowElbowDownLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowElbowDownLeft: ImageVector? = null
