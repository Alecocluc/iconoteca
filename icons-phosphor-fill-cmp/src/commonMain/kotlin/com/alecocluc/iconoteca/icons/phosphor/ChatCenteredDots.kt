package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.ChatCenteredDots: ImageVector
    get() {
        if (_ChatCenteredDots != null) {
            return _ChatCenteredDots!!
        }
        _ChatCenteredDots = ImageVector.Builder(
            name = "ChatCenteredDots",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 40f)
                horizontalLineTo(40f)
                arcTo(16f, 16f, 0f, false, false, 24f, 56f)
                verticalLineTo(184f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                lineToRelative(59.5f, 0.06f)
                lineToRelative(14.78f, 24.17f)
                arcToRelative(16f, 16f, 0f, false, false, 27.41f, 0.06f)
                lineTo(156.53f, 200f)
                horizontalLineTo(216f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(56f)
                arcTo(16f, 16f, 0f, false, false, 216f, 40f)
                close()
                moveTo(84f, 132f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 84f, 132f)
                close()
                moveToRelative(44f, 0f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 128f, 132f)
                close()
                moveToRelative(44f, 0f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 172f, 132f)
                close()
            }
        }.build()
        return _ChatCenteredDots!!
    }

@Suppress("ObjectPropertyName")
private var _ChatCenteredDots: ImageVector? = null
