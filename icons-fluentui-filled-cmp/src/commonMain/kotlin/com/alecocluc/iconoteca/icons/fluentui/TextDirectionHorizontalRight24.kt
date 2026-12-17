package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextDirectionHorizontalRight24: ImageVector
    get() {
        if (_TextDirectionHorizontalRight24 != null) {
            return _TextDirectionHorizontalRight24!!
        }
        _TextDirectionHorizontalRight24 = ImageVector.Builder(
            name = "TextDirectionHorizontalRight24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.75f, 3f)
                arcToRelative(1f, 1f, 0f, false, true, 0.92f, 0.62f)
                lineToRelative(3.75f, 9f)
                arcToRelative(1f, 1f, 0f, true, true, -1.84f, 0.76f)
                lineToRelative(-1f, -2.38f)
                horizontalLineTo(5.92f)
                lineToRelative(-1f, 2.38f)
                arcToRelative(1f, 1f, 0f, false, true, -1.84f, -0.76f)
                lineToRelative(3.75f, -9f)
                arcTo(1f, 1f, 0f, false, true, 7.75f, 3f)
                close()
                moveToRelative(0f, 3.6f)
                lineToRelative(-1f, 2.4f)
                horizontalLineToRelative(2f)
                lineToRelative(-1f, -2.4f)
                close()
                moveToRelative(9.54f, -1.3f)
                arcToRelative(1f, 1f, 0f, false, true, 1.42f, 0f)
                lineToRelative(1.92f, 1.93f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.55f)
                lineToRelative(-1.92f, 1.93f)
                arcToRelative(1f, 1f, 0f, false, true, -1.42f, -1.42f)
                lineToRelative(0.3f, -0.29f)
                horizontalLineTo(13f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                horizontalLineToRelative(4.59f)
                lineToRelative(-0.3f, -0.3f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.4f)
                close()
                moveToRelative(1.42f, 9f)
                arcToRelative(1f, 1f, 0f, false, false, -1.42f, 1.4f)
                lineToRelative(0.3f, 0.3f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(13.59f)
                lineToRelative(-0.3f, 0.3f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, 1.4f)
                lineToRelative(2f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.4f)
                lineToRelative(-2f, -2f)
                close()
            }
        }.build()
        return _TextDirectionHorizontalRight24!!
    }

@Suppress("ObjectPropertyName")
private var _TextDirectionHorizontalRight24: ImageVector? = null
