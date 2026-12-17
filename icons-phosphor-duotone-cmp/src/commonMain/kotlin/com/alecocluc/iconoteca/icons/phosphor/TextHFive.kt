package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.TextHFive: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(240f, 64f)
                verticalLineTo(200f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(56f)
                horizontalLineTo(232f)
                arcTo(8f, 8f, 0f, false, true, 240f, 64f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(152f, 56f)
                verticalLineTo(176f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(124f)
                horizontalLineTo(48f)
                verticalLineToRelative(52f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(52f)
                horizontalLineToRelative(88f)
                verticalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
                moveToRelative(60f, 88f)
                arcToRelative(38.8f, 38.8f, 0f, false, false, -9.41f, 1.14f)
                lineTo(206.78f, 120f)
                horizontalLineTo(240f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(200f)
                arcToRelative(8f, 8f, 0f, false, false, -7.89f, 6.68f)
                lineToRelative(-8f, 48f)
                arcToRelative(8f, 8f, 0f, false, false, 13.6f, 6.92f)
                arcTo(19.73f, 19.73f, 0f, false, true, 212f, 160f)
                arcToRelative(20f, 20f, 0f, false, true, 0f, 40f)
                arcToRelative(19.73f, 19.73f, 0f, false, true, -14.29f, -5.6f)
                arcToRelative(8f, 8f, 0f, true, false, -11.42f, 11.2f)
                arcTo(35.54f, 35.54f, 0f, false, false, 212f, 216f)
                arcToRelative(36f, 36f, 0f, false, false, 0f, -72f)
                close()
            }
        }.build()
        return _TextHFive!!
    }

@Suppress("ObjectPropertyName")
private var _TextHFive: ImageVector? = null
