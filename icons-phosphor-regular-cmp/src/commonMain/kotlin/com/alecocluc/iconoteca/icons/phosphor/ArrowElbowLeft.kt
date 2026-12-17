package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.ArrowElbowLeft: ImageVector
    get() {
        if (_ArrowElbowLeft != null) {
            return _ArrowElbowLeft!!
        }
        _ArrowElbowLeft = ImageVector.Builder(
            name = "ArrowElbowLeft",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(237.66f, 101.66f)
                lineToRelative(-96f, 96f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 0f)
                lineTo(32f, 99.31f)
                verticalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(43.31f)
                lineTo(136f, 180.69f)
                lineToRelative(90.34f, -90.35f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 11.32f)
                close()
            }
        }.build()
        return _ArrowElbowLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowElbowLeft: ImageVector? = null
