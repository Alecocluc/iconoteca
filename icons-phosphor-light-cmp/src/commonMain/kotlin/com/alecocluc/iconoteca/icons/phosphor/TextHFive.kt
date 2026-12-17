package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.TextHFive: ImageVector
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
                moveTo(246f, 180f)
                arcToRelative(34f, 34f, 0f, false, true, -34f, 34f)
                arcToRelative(33.6f, 33.6f, 0f, false, true, -24.29f, -9.8f)
                arcToRelative(6f, 6f, 0f, false, true, 8.58f, -8.4f)
                arcTo(21.65f, 21.65f, 0f, false, false, 212f, 202f)
                arcToRelative(22f, 22f, 0f, false, false, 0f, -44f)
                arcToRelative(21.65f, 21.65f, 0f, false, false, -15.71f, 6.2f)
                arcTo(6f, 6f, 0f, false, true, 186.08f, 159f)
                lineToRelative(8f, -48f)
                arcToRelative(6f, 6f, 0f, false, true, 5.92f, -5f)
                horizontalLineToRelative(40f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(205.08f)
                lineToRelative(-5f, 30f)
                arcTo(36f, 36f, 0f, false, true, 212f, 146f)
                arcTo(34f, 34f, 0f, false, true, 246f, 180f)
                close()
                moveTo(144f, 50f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(54f)
                horizontalLineTo(46f)
                verticalLineTo(56f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineTo(176f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(122f)
                horizontalLineToRelative(92f)
                verticalLineToRelative(54f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(56f)
                arcTo(6f, 6f, 0f, false, false, 144f, 50f)
                close()
            }
        }.build()
        return _TextHFive!!
    }

@Suppress("ObjectPropertyName")
private var _TextHFive: ImageVector? = null
