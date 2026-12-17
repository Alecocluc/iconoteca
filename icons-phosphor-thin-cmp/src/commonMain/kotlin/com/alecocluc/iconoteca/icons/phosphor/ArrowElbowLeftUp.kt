package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ArrowElbowLeftUp: ImageVector
    get() {
        if (_ArrowElbowLeftUp != null) {
            return _ArrowElbowLeftUp!!
        }
        _ArrowElbowLeftUp = ImageVector.Builder(
            name = "ArrowElbowLeftUp",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(228f, 192f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(80f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(57.66f)
                lineTo(34.83f, 98.83f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, -5.66f)
                lineToRelative(48f, -48f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, 0f)
                lineToRelative(48f, 48f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, 5.66f)
                lineTo(84f, 57.66f)
                verticalLineTo(188f)
                horizontalLineTo(224f)
                arcTo(4f, 4f, 0f, false, true, 228f, 192f)
                close()
            }
        }.build()
        return _ArrowElbowLeftUp!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowElbowLeftUp: ImageVector? = null
