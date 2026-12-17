package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.ArrowElbowLeftUp: ImageVector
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
                moveTo(232f, 192f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(67.31f)
                lineTo(37.66f, 101.66f)
                arcTo(8f, 8f, 0f, false, true, 26.34f, 90.34f)
                lineToRelative(48f, -48f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 0f)
                lineToRelative(48f, 48f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 11.32f)
                lineTo(88f, 67.31f)
                verticalLineTo(184f)
                horizontalLineTo(224f)
                arcTo(8f, 8f, 0f, false, true, 232f, 192f)
                close()
            }
        }.build()
        return _ArrowElbowLeftUp!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowElbowLeftUp: ImageVector? = null
