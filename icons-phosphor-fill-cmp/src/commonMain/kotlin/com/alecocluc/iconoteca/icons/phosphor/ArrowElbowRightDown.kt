package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.ArrowElbowRightDown: ImageVector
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
                moveTo(229.66f, 165.66f)
                lineToRelative(-48f, 48f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 0f)
                lineToRelative(-48f, -48f)
                arcTo(8f, 8f, 0f, false, true, 128f, 152f)
                horizontalLineToRelative(40f)
                verticalLineTo(72f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(176f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                verticalLineToRelative(88f)
                horizontalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, true, 5.66f, 13.66f)
                close()
            }
        }.build()
        return _ArrowElbowRightDown!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowElbowRightDown: ImageVector? = null
