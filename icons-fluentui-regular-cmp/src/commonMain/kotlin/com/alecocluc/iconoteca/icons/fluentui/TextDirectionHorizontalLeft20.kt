package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextDirectionHorizontalLeft20: ImageVector
    get() {
        if (_TextDirectionHorizontalLeft20 != null) {
            return _TextDirectionHorizontalLeft20!!
        }
        _TextDirectionHorizontalLeft20 = ImageVector.Builder(
            name = "TextDirectionHorizontalLeft20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.5f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.47f, 0.32f)
                lineToRelative(-3f, 8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.94f, 0.36f)
                lineToRelative(1f, -2.68f)
                horizontalLineToRelative(3.06f)
                lineToRelative(1f, 2.68f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.94f, -0.36f)
                lineToRelative(-3f, -8f)
                arcTo(0.5f, 0.5f, 0f, false, false, 13.5f, 3f)
                close()
                moveToRelative(0f, 1.92f)
                lineTo(14.65f, 8f)
                horizontalLineToRelative(-2.3f)
                lineToRelative(1.15f, -3.08f)
                close()
                moveToRelative(-8.35f, -0.77f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, 0.7f)
                lineTo(4.71f, 6f)
                horizontalLineTo(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(4.7f)
                lineToRelative(1.15f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, 0.7f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                lineToRelative(2f, -2f)
                close()
                moveToRelative(0f, 8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.7f)
                lineTo(4.71f, 14f)
                horizontalLineTo(16.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(4.7f)
                lineToRelative(1.15f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                lineToRelative(2f, -2f)
                close()
            }
        }.build()
        return _TextDirectionHorizontalLeft20!!
    }

@Suppress("ObjectPropertyName")
private var _TextDirectionHorizontalLeft20: ImageVector? = null
