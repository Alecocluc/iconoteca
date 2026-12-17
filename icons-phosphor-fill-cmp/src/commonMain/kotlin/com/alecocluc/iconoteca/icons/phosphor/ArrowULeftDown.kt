package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.ArrowULeftDown: ImageVector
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
                moveTo(208f, 88f)
                verticalLineToRelative(88f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(88f)
                arcToRelative(48f, 48f, 0f, false, false, -96f, 0f)
                verticalLineToRelative(80f)
                horizontalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, true, 5.66f, 13.66f)
                lineToRelative(-48f, 48f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 0f)
                lineToRelative(-48f, -48f)
                arcTo(8f, 8f, 0f, false, true, 40f, 168f)
                horizontalLineTo(80f)
                verticalLineTo(88f)
                arcToRelative(64f, 64f, 0f, false, true, 128f, 0f)
                close()
            }
        }.build()
        return _ArrowULeftDown!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowULeftDown: ImageVector? = null
