package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ChatCircleText: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 128f)
                arcTo(96f, 96f, 0f, false, true, 79.93f, 211.11f)
                horizontalLineToRelative(0f)
                lineTo(42.54f, 223.58f)
                arcToRelative(8f, 8f, 0f, false, true, -10.12f, -10.12f)
                lineToRelative(12.47f, -37.39f)
                horizontalLineToRelative(0f)
                arcTo(96f, 96f, 0f, true, true, 224f, 128f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 24f)
                arcTo(104f, 104f, 0f, false, false, 36.18f, 176.88f)
                lineTo(24.83f, 210.93f)
                arcToRelative(16f, 16f, 0f, false, false, 20.24f, 20.24f)
                lineToRelative(34.05f, -11.35f)
                arcTo(104f, 104f, 0f, true, false, 128f, 24f)
                close()
                moveToRelative(0f, 192f)
                arcToRelative(87.87f, 87.87f, 0f, false, true, -44.06f, -11.81f)
                arcToRelative(8f, 8f, 0f, false, false, -4f, -1.08f)
                arcToRelative(7.85f, 7.85f, 0f, false, false, -2.53f, 0.42f)
                lineTo(40f, 216f)
                lineTo(52.47f, 178.6f)
                arcToRelative(8f, 8f, 0f, false, false, -0.66f, -6.54f)
                arcTo(88f, 88f, 0f, true, true, 128f, 216f)
                close()
                moveToRelative(40f, -104f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(64f)
                arcTo(8f, 8f, 0f, false, true, 168f, 112f)
                close()
                moveToRelative(0f, 32f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(64f)
                arcTo(8f, 8f, 0f, false, true, 168f, 144f)
                close()
            }
        }.build()
        return _ChatCircleText!!
    }

@Suppress("ObjectPropertyName")
private var _ChatCircleText: ImageVector? = null
