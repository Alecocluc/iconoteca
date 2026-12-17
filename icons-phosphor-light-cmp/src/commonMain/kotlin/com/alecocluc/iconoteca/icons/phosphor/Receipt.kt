package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Receipt: ImageVector
    get() {
        if (_Receipt != null) {
            return _Receipt!!
        }
        _Receipt = ImageVector.Builder(
            name = "Receipt",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(182f, 104f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(80f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(96f)
                arcTo(6f, 6f, 0f, false, true, 182f, 104f)
                close()
                moveToRelative(-6f, 26f)
                horizontalLineTo(80f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(96f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveToRelative(54f, -74f)
                verticalLineTo(208f)
                arcToRelative(6f, 6f, 0f, false, true, -2.85f, 5.1f)
                arcToRelative(5.93f, 5.93f, 0f, false, true, -3.15f, 0.9f)
                arcToRelative(6f, 6f, 0f, false, true, -2.68f, -0.63f)
                lineTo(192f, 198.71f)
                lineToRelative(-29.32f, 14.66f)
                arcToRelative(6f, 6f, 0f, false, true, -5.36f, 0f)
                lineTo(128f, 198.71f)
                lineTo(98.68f, 213.37f)
                arcToRelative(6f, 6f, 0f, false, true, -5.36f, 0f)
                lineTo(64f, 198.71f)
                lineTo(34.68f, 213.37f)
                arcTo(6f, 6f, 0f, false, true, 26f, 208f)
                verticalLineTo(56f)
                arcTo(14f, 14f, 0f, false, true, 40f, 42f)
                horizontalLineTo(216f)
                arcTo(14f, 14f, 0f, false, true, 230f, 56f)
                close()
                moveToRelative(-12f, 0f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(40f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineTo(198.29f)
                lineToRelative(23.32f, -11.66f)
                arcToRelative(6f, 6f, 0f, false, true, 5.36f, 0f)
                lineTo(96f, 201.29f)
                lineToRelative(29.32f, -14.66f)
                arcToRelative(6f, 6f, 0f, false, true, 5.36f, 0f)
                lineTo(160f, 201.29f)
                lineToRelative(29.32f, -14.66f)
                arcToRelative(6f, 6f, 0f, false, true, 5.36f, 0f)
                lineTo(218f, 198.29f)
                close()
            }
        }.build()
        return _Receipt!!
    }

@Suppress("ObjectPropertyName")
private var _Receipt: ImageVector? = null
