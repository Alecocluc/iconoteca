package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.ArrowElbowDownRight: ImageVector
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
                moveTo(213.66f, 181.66f)
                lineToRelative(-48f, 48f)
                arcTo(8f, 8f, 0f, false, true, 152f, 224f)
                verticalLineTo(184f)
                horizontalLineTo(64f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineTo(168f)
                horizontalLineToRelative(80f)
                verticalLineTo(128f)
                arcToRelative(8f, 8f, 0f, false, true, 13.66f, -5.66f)
                lineToRelative(48f, 48f)
                arcTo(8f, 8f, 0f, false, true, 213.66f, 181.66f)
                close()
            }
        }.build()
        return _ArrowElbowDownRight!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowElbowDownRight: ImageVector? = null
