package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ChatCircleText: ImageVector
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
                moveTo(166f, 112f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(64f)
                arcTo(6f, 6f, 0f, false, true, 166f, 112f)
                close()
                moveToRelative(-6f, 26f)
                horizontalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(64f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveToRelative(70f, -10f)
                arcTo(102f, 102f, 0f, false, true, 79.31f, 217.65f)
                lineTo(44.44f, 229.27f)
                arcToRelative(14f, 14f, 0f, false, true, -17.71f, -17.71f)
                lineToRelative(11.62f, -34.87f)
                arcTo(102f, 102f, 0f, true, true, 230f, 128f)
                close()
                moveToRelative(-12f, 0f)
                arcTo(90f, 90f, 0f, true, false, 50.08f, 173.06f)
                arcToRelative(6f, 6f, 0f, false, true, 0.5f, 4.91f)
                lineTo(38.12f, 215.35f)
                arcToRelative(2f, 2f, 0f, false, false, 2.53f, 2.53f)
                lineTo(78f, 205.42f)
                arcToRelative(6.2f, 6.2f, 0f, false, true, 1.9f, -0.31f)
                arcToRelative(6.09f, 6.09f, 0f, false, true, 3f, 0.81f)
                arcTo(90f, 90f, 0f, false, false, 218f, 128f)
                close()
            }
        }.build()
        return _ChatCircleText!!
    }

@Suppress("ObjectPropertyName")
private var _ChatCircleText: ImageVector? = null
