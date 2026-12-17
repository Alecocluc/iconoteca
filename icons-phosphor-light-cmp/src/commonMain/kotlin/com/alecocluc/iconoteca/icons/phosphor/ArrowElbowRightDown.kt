package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ArrowElbowRightDown: ImageVector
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
                moveTo(228.24f, 164.24f)
                lineToRelative(-48f, 48f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, 0f)
                lineToRelative(-48f, -48f)
                arcToRelative(6f, 6f, 0f, true, true, 8.48f, -8.48f)
                lineTo(170f, 193.51f)
                verticalLineTo(70f)
                horizontalLineTo(32f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineTo(176f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, 6f)
                verticalLineTo(193.51f)
                lineToRelative(37.76f, -37.75f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, 8.48f)
                close()
            }
        }.build()
        return _ArrowElbowRightDown!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowElbowRightDown: ImageVector? = null
