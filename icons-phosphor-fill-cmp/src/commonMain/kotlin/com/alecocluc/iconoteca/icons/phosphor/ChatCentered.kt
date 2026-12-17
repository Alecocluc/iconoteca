package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.ChatCentered: ImageVector
    get() {
        if (_ChatCentered != null) {
            return _ChatCentered!!
        }
        _ChatCentered = ImageVector.Builder(
            name = "ChatCentered",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 56f)
                verticalLineTo(184f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(156.53f)
                lineToRelative(-14.84f, 24.29f)
                arcToRelative(16f, 16f, 0f, false, true, -27.41f, -0.06f)
                lineTo(99.5f, 200.06f)
                lineTo(40f, 200f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(56f)
                arcTo(16f, 16f, 0f, false, true, 40f, 40f)
                horizontalLineTo(216f)
                arcTo(16f, 16f, 0f, false, true, 232f, 56f)
                close()
            }
        }.build()
        return _ChatCentered!!
    }

@Suppress("ObjectPropertyName")
private var _ChatCentered: ImageVector? = null
