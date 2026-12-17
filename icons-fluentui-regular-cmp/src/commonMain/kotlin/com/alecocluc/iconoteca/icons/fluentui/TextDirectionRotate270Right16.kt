package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextDirectionRotate270Right16: ImageVector
    get() {
        if (_TextDirectionRotate270Right16 != null) {
            return _TextDirectionRotate270Right16!!
        }
        _TextDirectionRotate270Right16 = ImageVector.Builder(
            name = "TextDirectionRotate270Right16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.82f, 8.03f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.36f, 0.94f)
                lineTo(7f, 9.8f)
                verticalLineToRelative(2.4f)
                lineToRelative(2.18f, 0.83f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.36f, 0.94f)
                lineToRelative(-6.5f, -2.5f)
                lineToRelative(-0.07f, -0.04f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.07f, -0.9f)
                lineToRelative(6.5f, -2.5f)
                close()
                moveToRelative(2.33f, -5.88f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, 0.7f)
                lineTo(12f, 3.71f)
                verticalLineToRelative(9.79f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                verticalLineTo(3.7f)
                lineTo(9.85f, 4.86f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineToRelative(2f, -2f)
                close()
                moveTo(3.89f, 11f)
                lineToRelative(2.11f, 0.81f)
                verticalLineToRelative(-1.62f)
                lineTo(3.9f, 11f)
                close()
                moveToRelative(1.26f, -8.85f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, 0.7f)
                lineTo(6f, 3.71f)
                verticalLineTo(7.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(3.7f)
                lineTo(3.85f, 4.86f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineToRelative(2f, -2f)
                close()
            }
        }.build()
        return _TextDirectionRotate270Right16!!
    }

@Suppress("ObjectPropertyName")
private var _TextDirectionRotate270Right16: ImageVector? = null
