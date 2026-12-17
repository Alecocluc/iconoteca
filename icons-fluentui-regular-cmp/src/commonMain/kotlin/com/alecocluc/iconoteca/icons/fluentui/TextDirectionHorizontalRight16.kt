package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextDirectionHorizontalRight16: ImageVector
    get() {
        if (_TextDirectionHorizontalRight16 != null) {
            return _TextDirectionHorizontalRight16!!
        }
        _TextDirectionHorizontalRight16 = ImageVector.Builder(
            name = "TextDirectionHorizontalRight16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.15f, 9.15f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(2f, 2f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineTo(12.29f, 12f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(9.8f)
                lineToRelative(-1.15f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
                moveTo(5f, 2f)
                curveToRelative(0.2f, 0f, 0.4f, 0.13f, 0.47f, 0.32f)
                lineToRelative(2.5f, 6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.94f, 0.36f)
                lineTo(6.2f, 7f)
                horizontalLineTo(3.8f)
                lineToRelative(-0.83f, 2.18f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.94f, -0.36f)
                lineToRelative(2.5f, -6.5f)
                lineToRelative(0.04f, -0.07f)
                arcTo(0.5f, 0.5f, 0f, false, true, 5f, 2f)
                close()
                moveToRelative(6.15f, 1.15f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(2f, 2f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineTo(12.29f, 6f)
                horizontalLineTo(8.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(3.8f)
                lineToRelative(-1.15f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
                moveTo(4.19f, 6f)
                horizontalLineTo(5.8f)
                lineTo(5f, 3.9f)
                lineTo(4.19f, 6f)
                close()
            }
        }.build()
        return _TextDirectionHorizontalRight16!!
    }

@Suppress("ObjectPropertyName")
private var _TextDirectionHorizontalRight16: ImageVector? = null
