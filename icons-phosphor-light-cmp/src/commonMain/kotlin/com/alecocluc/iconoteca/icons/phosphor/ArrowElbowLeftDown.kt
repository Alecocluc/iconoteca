package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ArrowElbowLeftDown: ImageVector
    get() {
        if (_ArrowElbowLeftDown != null) {
            return _ArrowElbowLeftDown!!
        }
        _ArrowElbowLeftDown = ImageVector.Builder(
            name = "ArrowElbowLeftDown",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(230f, 64f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(86f)
                verticalLineTo(193.51f)
                lineToRelative(37.76f, -37.75f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, 8.48f)
                lineToRelative(-48f, 48f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, 0f)
                lineToRelative(-48f, -48f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, -8.48f)
                lineTo(74f, 193.51f)
                verticalLineTo(64f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, -6f)
                horizontalLineTo(224f)
                arcTo(6f, 6f, 0f, false, true, 230f, 64f)
                close()
            }
        }.build()
        return _ArrowElbowLeftDown!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowElbowLeftDown: ImageVector? = null
