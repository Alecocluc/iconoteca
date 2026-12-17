package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ArrowElbowRightDown: ImageVector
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
                moveTo(232.49f, 168.49f)
                lineToRelative(-48f, 48f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 0f)
                lineToRelative(-48f, -48f)
                arcToRelative(12f, 12f, 0f, true, true, 17f, -17f)
                lineTo(164f, 179f)
                verticalLineTo(76f)
                horizontalLineTo(32f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineTo(176f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, 12f)
                verticalLineTo(179f)
                lineToRelative(27.51f, -27.52f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, 17f)
                close()
            }
        }.build()
        return _ArrowElbowRightDown!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowElbowRightDown: ImageVector? = null
