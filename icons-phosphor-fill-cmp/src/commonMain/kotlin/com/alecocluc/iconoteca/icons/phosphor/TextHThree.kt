package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.TextHThree: ImageVector
    get() {
        if (_TextHThree != null) {
            return _TextHThree!!
        }
        _TextHThree = ImageVector.Builder(
            name = "TextHThree",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 32f)
                horizontalLineTo(48f)
                arcTo(16f, 16f, 0f, false, false, 32f, 48f)
                verticalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(48f)
                arcTo(16f, 16f, 0f, false, false, 208f, 32f)
                close()
                moveTo(128f, 160f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(128f)
                horizontalLineTo(72f)
                verticalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(32f)
                horizontalLineToRelative(40f)
                verticalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
                moveToRelative(40f, 24f)
                arcToRelative(32f, 32f, 0f, false, true, -21.34f, -8.15f)
                arcToRelative(8f, 8f, 0f, true, true, 10.68f, -11.92f)
                arcTo(16f, 16f, 0f, true, false, 168f, 136f)
                arcToRelative(8f, 8f, 0f, false, true, -6.4f, -12.8f)
                lineTo(176f, 104f)
                horizontalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, true, 6.4f, 12.8f)
                lineToRelative(-16.71f, 22.28f)
                arcTo(32f, 32f, 0f, false, true, 168f, 184f)
                close()
            }
        }.build()
        return _TextHThree!!
    }

@Suppress("ObjectPropertyName")
private var _TextHThree: ImageVector? = null
