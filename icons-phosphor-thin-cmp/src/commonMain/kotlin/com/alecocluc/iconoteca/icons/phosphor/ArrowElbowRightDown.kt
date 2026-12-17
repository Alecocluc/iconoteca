package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ArrowElbowRightDown: ImageVector
    get() {
        if (_ArrowElbowRightDown != null) {
            return _ArrowElbowRightDown!!
        }
        _ArrowElbowRightDown = ImageVector.Builder(
            name = "ArrowElbowRightDown",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(226.83f, 162.83f)
                lineToRelative(-48f, 48f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, 0f)
                lineToRelative(-48f, -48f)
                arcToRelative(4f, 4f, 0f, true, true, 5.66f, -5.66f)
                lineTo(172f, 198.34f)
                verticalLineTo(68f)
                horizontalLineTo(32f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineTo(176f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineTo(198.34f)
                lineToRelative(41.17f, -41.17f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, 5.66f)
                close()
            }
        }.build()
        return _ArrowElbowRightDown!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowElbowRightDown: ImageVector? = null
