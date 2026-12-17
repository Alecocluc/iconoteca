package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextDirectionRotate270Right20: ImageVector
    get() {
        if (_TextDirectionRotate270Right20 != null) {
            return _TextDirectionRotate270Right20!!
        }
        _TextDirectionRotate270Right20 = ImageVector.Builder(
            name = "TextDirectionRotate270Right20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.85f, 5.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, 0.7f)
                lineTo(7f, 4.71f)
                verticalLineTo(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(4.7f)
                lineTo(4.85f, 5.86f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, -0.7f)
                lineToRelative(2f, -2f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(2f, 2f)
                close()
                moveToRelative(8f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, 0.7f)
                lineTo(15f, 4.71f)
                verticalLineTo(16.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(4.7f)
                lineToRelative(-1.15f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, -0.7f)
                lineToRelative(2f, -2f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(2f, 2f)
                close()
                moveTo(3f, 13.5f)
                curveToRelative(0f, -0.2f, 0.13f, -0.4f, 0.32f, -0.47f)
                lineToRelative(8f, -3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.36f, 0.94f)
                lineToRelative(-2.68f, 1f)
                verticalLineToRelative(3.06f)
                lineToRelative(2.68f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.36f, 0.94f)
                lineToRelative(-8f, -3f)
                arcTo(0.5f, 0.5f, 0f, false, true, 3f, 13.5f)
                close()
                moveToRelative(1.92f, 0f)
                lineTo(8f, 14.65f)
                verticalLineToRelative(-2.3f)
                lineTo(4.92f, 13.5f)
                close()
            }
        }.build()
        return _TextDirectionRotate270Right20!!
    }

@Suppress("ObjectPropertyName")
private var _TextDirectionRotate270Right20: ImageVector? = null
