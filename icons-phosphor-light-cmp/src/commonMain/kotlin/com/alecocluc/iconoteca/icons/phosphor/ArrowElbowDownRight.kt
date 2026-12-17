package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ArrowElbowDownRight: ImageVector
    get() {
        if (_ArrowElbowDownRight != null) {
            return _ArrowElbowDownRight!!
        }
        _ArrowElbowDownRight = ImageVector.Builder(
            name = "ArrowElbowDownRight",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(212.24f, 180.24f)
                lineToRelative(-48f, 48f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, -8.48f)
                lineTo(193.51f, 182f)
                horizontalLineTo(64f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, -6f)
                verticalLineTo(32f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                verticalLineTo(170f)
                horizontalLineTo(193.51f)
                lineToRelative(-37.75f, -37.76f)
                arcToRelative(6f, 6f, 0f, true, true, 8.48f, -8.48f)
                lineToRelative(48f, 48f)
                arcTo(6f, 6f, 0f, false, true, 212.24f, 180.24f)
                close()
            }
        }.build()
        return _ArrowElbowDownRight!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowElbowDownRight: ImageVector? = null
