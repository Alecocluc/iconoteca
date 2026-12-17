package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ArrowULeftUp: ImageVector
    get() {
        if (_ArrowULeftUp != null) {
            return _ArrowULeftUp!!
        }
        _ArrowULeftUp = ImageVector.Builder(
            name = "ArrowULeftUp",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(204f, 80f)
                verticalLineToRelative(88f)
                arcToRelative(60f, 60f, 0f, false, true, -120f, 0f)
                verticalLineTo(41.66f)
                lineTo(42.83f, 82.83f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, -5.66f)
                lineToRelative(48f, -48f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, 0f)
                lineToRelative(48f, 48f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, 5.66f)
                lineTo(92f, 41.66f)
                verticalLineTo(168f)
                arcToRelative(52f, 52f, 0f, false, false, 104f, 0f)
                verticalLineTo(80f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
            }
        }.build()
        return _ArrowULeftUp!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowULeftUp: ImageVector? = null
