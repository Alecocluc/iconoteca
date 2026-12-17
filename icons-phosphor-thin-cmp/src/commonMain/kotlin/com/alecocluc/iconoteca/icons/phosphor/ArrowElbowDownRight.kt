package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ArrowElbowDownRight: ImageVector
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
                moveTo(210.83f, 178.83f)
                lineToRelative(-48f, 48f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, -5.66f)
                lineTo(198.34f, 180f)
                horizontalLineTo(64f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(32f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                verticalLineTo(172f)
                horizontalLineTo(198.34f)
                lineToRelative(-41.17f, -41.17f)
                arcToRelative(4f, 4f, 0f, true, true, 5.66f, -5.66f)
                lineToRelative(48f, 48f)
                arcTo(4f, 4f, 0f, false, true, 210.83f, 178.83f)
                close()
            }
        }.build()
        return _ArrowElbowDownRight!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowElbowDownRight: ImageVector? = null
