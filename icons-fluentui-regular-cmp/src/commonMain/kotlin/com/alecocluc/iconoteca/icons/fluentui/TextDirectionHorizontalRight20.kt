package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextDirectionHorizontalRight20: ImageVector
    get() {
        if (_TextDirectionHorizontalRight20 != null) {
            return _TextDirectionHorizontalRight20!!
        }
        _TextDirectionHorizontalRight20 = ImageVector.Builder(
            name = "TextDirectionHorizontalRight20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.5f, 3f)
                curveToRelative(0.2f, 0f, 0.4f, 0.13f, 0.47f, 0.32f)
                lineToRelative(3f, 8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.94f, 0.36f)
                lineTo(8.03f, 9f)
                horizontalLineTo(4.97f)
                lineToRelative(-1f, 2.68f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.94f, -0.36f)
                lineToRelative(3f, -8f)
                arcTo(0.5f, 0.5f, 0f, false, true, 6.5f, 3f)
                close()
                moveToRelative(0f, 1.92f)
                lineTo(5.35f, 8f)
                horizontalLineToRelative(2.3f)
                lineTo(6.5f, 4.92f)
                close()
                moveToRelative(8.35f, -0.77f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineTo(15.29f, 6f)
                horizontalLineTo(10.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(4.8f)
                lineToRelative(-1.15f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, 0.7f)
                lineToRelative(2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                lineToRelative(-2f, -2f)
                close()
                moveToRelative(0f, 8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineTo(15.29f, 14f)
                horizontalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(11.8f)
                lineToRelative(-1.15f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                lineToRelative(-2f, -2f)
                close()
            }
        }.build()
        return _TextDirectionHorizontalRight20!!
    }

@Suppress("ObjectPropertyName")
private var _TextDirectionHorizontalRight20: ImageVector? = null
