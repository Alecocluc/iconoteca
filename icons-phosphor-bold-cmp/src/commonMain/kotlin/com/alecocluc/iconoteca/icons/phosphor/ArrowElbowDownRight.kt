package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ArrowElbowDownRight: ImageVector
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
                moveTo(216.49f, 184.49f)
                lineToRelative(-48f, 48f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, -17f)
                lineTo(179f, 188f)
                horizontalLineTo(64f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                verticalLineTo(32f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineTo(164f)
                horizontalLineTo(179f)
                lineToRelative(-27.52f, -27.51f)
                arcToRelative(12f, 12f, 0f, true, true, 17f, -17f)
                lineToRelative(48f, 48f)
                arcTo(12f, 12f, 0f, false, true, 216.49f, 184.49f)
                close()
            }
        }.build()
        return _ArrowElbowDownRight!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowElbowDownRight: ImageVector? = null
