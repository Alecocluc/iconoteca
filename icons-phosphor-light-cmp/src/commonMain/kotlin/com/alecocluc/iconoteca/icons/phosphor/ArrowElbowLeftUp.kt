package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ArrowElbowLeftUp: ImageVector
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
                moveTo(230f, 192f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(80f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, -6f)
                verticalLineTo(62.49f)
                lineTo(36.24f, 100.24f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, -8.48f)
                lineToRelative(48f, -48f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, 0f)
                lineToRelative(48f, 48f)
                arcToRelative(6f, 6f, 0f, true, true, -8.48f, 8.48f)
                lineTo(86f, 62.49f)
                verticalLineTo(186f)
                horizontalLineTo(224f)
                arcTo(6f, 6f, 0f, false, true, 230f, 192f)
                close()
            }
        }.build()
        return _ArrowElbowLeftUp!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowElbowLeftUp: ImageVector? = null
