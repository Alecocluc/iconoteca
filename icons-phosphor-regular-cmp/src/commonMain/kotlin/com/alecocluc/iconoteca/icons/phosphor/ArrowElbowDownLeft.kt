package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.ArrowElbowDownLeft: ImageVector
    get() {
        if (_ArrowElbowDownLeft != null) {
            return _ArrowElbowDownLeft!!
        }
        _ArrowElbowDownLeft = ImageVector.Builder(
            name = "ArrowElbowDownLeft",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 32f)
                verticalLineTo(176f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(67.31f)
                lineToRelative(34.35f, 34.34f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 11.32f)
                lineToRelative(-48f, -48f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -11.32f)
                lineToRelative(48f, -48f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 11.32f)
                lineTo(67.31f, 168f)
                horizontalLineTo(184f)
                verticalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
            }
        }.build()
        return _ArrowElbowDownLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowElbowDownLeft: ImageVector? = null
