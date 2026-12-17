package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.ChatCircleText: ImageVector
    get() {
        if (_ChatCircleText != null) {
            return _ChatCircleText!!
        }
        _ChatCircleText = ImageVector.Builder(
            name = "ChatCircleText",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(168f, 112f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(64f)
                arcTo(8f, 8f, 0f, false, true, 168f, 112f)
                close()
                moveToRelative(-8f, 24f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveToRelative(72f, -8f)
                arcTo(104f, 104f, 0f, false, true, 79.12f, 219.82f)
                lineTo(45.07f, 231.17f)
                arcToRelative(16f, 16f, 0f, false, true, -20.24f, -20.24f)
                lineToRelative(11.35f, -34.05f)
                arcTo(104f, 104f, 0f, true, true, 232f, 128f)
                close()
                moveToRelative(-16f, 0f)
                arcTo(88f, 88f, 0f, true, false, 51.81f, 172.06f)
                arcToRelative(8f, 8f, 0f, false, true, 0.66f, 6.54f)
                lineTo(40f, 216f)
                lineTo(77.4f, 203.53f)
                arcToRelative(7.85f, 7.85f, 0f, false, true, 2.53f, -0.42f)
                arcToRelative(8f, 8f, 0f, false, true, 4f, 1.08f)
                arcTo(88f, 88f, 0f, false, false, 216f, 128f)
                close()
            }
        }.build()
        return _ChatCircleText!!
    }

@Suppress("ObjectPropertyName")
private var _ChatCircleText: ImageVector? = null
