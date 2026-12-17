package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextDirectionHorizontalLeft24: ImageVector
    get() {
        if (_TextDirectionHorizontalLeft24 != null) {
            return _TextDirectionHorizontalLeft24!!
        }
        _TextDirectionHorizontalLeft24 = ImageVector.Builder(
            name = "TextDirectionHorizontalLeft24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.25f, 3f)
                arcToRelative(1f, 1f, 0f, false, false, -0.92f, 0.62f)
                lineToRelative(-3.75f, 9f)
                arcToRelative(1f, 1f, 0f, true, false, 1.84f, 0.76f)
                lineToRelative(1f, -2.38f)
                horizontalLineToRelative(3.66f)
                lineToRelative(1f, 2.38f)
                arcToRelative(1f, 1f, 0f, false, false, 1.84f, -0.76f)
                lineToRelative(-3.75f, -9f)
                arcToRelative(1f, 1f, 0f, false, false, -0.92f, -0.62f)
                close()
                moveToRelative(0f, 3.6f)
                lineToRelative(1f, 2.4f)
                horizontalLineToRelative(-2f)
                lineToRelative(1f, -2.4f)
                close()
                moveTo(6.71f, 5.3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.42f, 0f)
                lineTo(3.37f, 7.22f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 1.55f)
                lineToRelative(1.92f, 1.93f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, -1.42f)
                lineTo(6.4f, 9f)
                horizontalLineTo(11f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                horizontalLineTo(6.41f)
                lineToRelative(0.3f, -0.3f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.4f)
                close()
                moveToRelative(-1.42f, 9f)
                arcToRelative(1f, 1f, 0f, false, true, 1.42f, 1.4f)
                lineToRelative(-0.3f, 0.3f)
                horizontalLineTo(20f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 2f)
                horizontalLineTo(6.41f)
                lineToRelative(0.3f, 0.3f)
                arcToRelative(1f, 1f, 0f, true, true, -1.42f, 1.4f)
                lineToRelative(-2f, -2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.4f)
                lineToRelative(2f, -2f)
                close()
            }
        }.build()
        return _TextDirectionHorizontalLeft24!!
    }

@Suppress("ObjectPropertyName")
private var _TextDirectionHorizontalLeft24: ImageVector? = null
