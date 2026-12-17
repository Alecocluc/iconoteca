package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.TextHFive: ImageVector
    get() {
        if (_TextHFive != null) {
            return _TextHFive!!
        }
        _TextHFive = ImageVector.Builder(
            name = "TextHFive",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(252f, 180f)
                arcToRelative(40f, 40f, 0f, false, true, -40f, 40f)
                arcToRelative(39.53f, 39.53f, 0f, false, true, -28.57f, -11.6f)
                arcToRelative(12f, 12f, 0f, true, true, 17.14f, -16.8f)
                arcTo(15.54f, 15.54f, 0f, false, false, 212f, 196f)
                arcToRelative(16f, 16f, 0f, false, false, 0f, -32f)
                arcToRelative(15.54f, 15.54f, 0f, false, false, -11.43f, 4.4f)
                arcTo(12f, 12f, 0f, false, true, 180.16f, 158f)
                lineToRelative(8f, -48f)
                arcTo(12f, 12f, 0f, false, true, 200f, 100f)
                horizontalLineToRelative(40f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(210.17f)
                lineToRelative(-2.71f, 16.23f)
                arcTo(45.39f, 45.39f, 0f, false, true, 212f, 140f)
                arcTo(40f, 40f, 0f, false, true, 252f, 180f)
                close()
                moveTo(144f, 44f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(48f)
                horizontalLineTo(52f)
                verticalLineTo(56f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineTo(176f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(128f)
                horizontalLineToRelative(80f)
                verticalLineToRelative(48f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(56f)
                arcTo(12f, 12f, 0f, false, false, 144f, 44f)
                close()
            }
        }.build()
        return _TextHFive!!
    }

@Suppress("ObjectPropertyName")
private var _TextHFive: ImageVector? = null
