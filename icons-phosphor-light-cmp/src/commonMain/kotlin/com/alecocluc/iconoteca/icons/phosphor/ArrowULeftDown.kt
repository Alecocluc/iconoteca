package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ArrowULeftDown: ImageVector
    get() {
        if (_ArrowULeftDown != null) {
            return _ArrowULeftDown!!
        }
        _ArrowULeftDown = ImageVector.Builder(
            name = "ArrowULeftDown",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(206f, 88f)
                verticalLineToRelative(88f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(88f)
                arcTo(50f, 50f, 0f, false, false, 94f, 88f)
                verticalLineTo(209.51f)
                lineToRelative(37.76f, -37.75f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, 8.48f)
                lineToRelative(-48f, 48f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, 0f)
                lineToRelative(-48f, -48f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, -8.48f)
                lineTo(82f, 209.51f)
                verticalLineTo(88f)
                arcToRelative(62f, 62f, 0f, false, true, 124f, 0f)
                close()
            }
        }.build()
        return _ArrowULeftDown!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowULeftDown: ImageVector? = null
