package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.StarFour: ImageVector
    get() {
        if (_StarFour != null) {
            return _StarFour!!
        }
        _StarFour = ImageVector.Builder(
            name = "StarFour",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(226.76f, 135.48f)
                lineToRelative(-63.45f, 23.07f)
                arcToRelative(8f, 8f, 0f, false, false, -4.76f, 4.76f)
                lineToRelative(-23.07f, 63.45f)
                arcToRelative(8f, 8f, 0f, false, true, -15f, 0f)
                lineTo(97.45f, 163.31f)
                arcToRelative(8f, 8f, 0f, false, false, -4.76f, -4.76f)
                lineTo(29.24f, 135.48f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -15f)
                lineTo(92.69f, 97.45f)
                arcToRelative(8f, 8f, 0f, false, false, 4.76f, -4.76f)
                lineToRelative(23.07f, -63.45f)
                arcToRelative(8f, 8f, 0f, false, true, 15f, 0f)
                lineToRelative(23.07f, 63.45f)
                arcToRelative(8f, 8f, 0f, false, false, 4.76f, 4.76f)
                lineToRelative(63.45f, 23.07f)
                arcTo(8f, 8f, 0f, false, true, 226.76f, 135.48f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(229.5f, 113f)
                lineTo(166.07f, 90f)
                lineTo(143f, 26.5f)
                arcToRelative(16f, 16f, 0f, false, false, -30f, 0f)
                lineTo(90f, 89.93f)
                lineTo(26.5f, 113f)
                arcToRelative(16f, 16f, 0f, false, false, 0f, 30f)
                lineToRelative(63.43f, 23f)
                lineTo(113f, 229.5f)
                arcToRelative(16f, 16f, 0f, false, false, 30f, 0f)
                lineToRelative(23.07f, -63.44f)
                lineTo(229.5f, 143f)
                arcToRelative(16f, 16f, 0f, false, false, 0f, -30f)
                close()
                moveToRelative(-68.93f, 38f)
                arcToRelative(16f, 16f, 0f, false, false, -9.54f, 9.54f)
                lineTo(128f, 223.9f)
                lineToRelative(-23f, -63.33f)
                arcTo(16f, 16f, 0f, false, false, 95.43f, 151f)
                lineTo(32.1f, 128f)
                lineToRelative(63.33f, -23f)
                arcTo(16f, 16f, 0f, false, false, 105f, 95.43f)
                lineTo(128f, 32.1f)
                lineToRelative(23f, 63.33f)
                arcToRelative(16f, 16f, 0f, false, false, 9.54f, 9.54f)
                lineToRelative(63.33f, 23f)
                close()
            }
        }.build()
        return _StarFour!!
    }

@Suppress("ObjectPropertyName")
private var _StarFour: ImageVector? = null
