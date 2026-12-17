package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.StickerAdd20: ImageVector
    get() {
        if (_StickerAdd20 != null) {
            return _StickerAdd20!!
        }
        _StickerAdd20 = ImageVector.Builder(
            name = "StickerAdd20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 6f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(3.6f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -7.78f, 3.34f)
                arcToRelative(4.23f, 4.23f, 0f, false, true, -1.73f, -0.68f)
                arcToRelative(1.97f, 1.97f, 0f, false, true, -0.14f, -0.11f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                verticalLineToRelative(0.01f)
                lineToRelative(0.02f, 0.02f)
                arcToRelative(2f, 2f, 0f, false, false, 0.22f, 0.18f)
                arcToRelative(5.22f, 5.22f, 0f, false, false, 2.14f, 0.87f)
                arcTo(5.56f, 5.56f, 0f, false, false, 9.6f, 17f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineTo(6f)
                close()
                moveToRelative(4.5f, 3f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
                moveToRelative(6f, -1f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, 2f, 0f)
                close()
                moveToRelative(5.5f, 6.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-4f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineTo(14f)
                horizontalLineToRelative(-1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(14f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(15f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(15f)
                verticalLineToRelative(-1.5f)
                close()
            }
        }.build()
        return _StickerAdd20!!
    }

@Suppress("ObjectPropertyName")
private var _StickerAdd20: ImageVector? = null
