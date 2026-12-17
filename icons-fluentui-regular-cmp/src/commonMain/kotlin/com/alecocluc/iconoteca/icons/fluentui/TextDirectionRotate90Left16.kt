package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextDirectionRotate90Left16: ImageVector
    get() {
        if (_TextDirectionRotate90Left16 != null) {
            return _TextDirectionRotate90Left16!!
        }
        _TextDirectionRotate90Left16 = ImageVector.Builder(
            name = "TextDirectionRotate90Left16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.15f, 2.15f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineTo(5f, 3.71f)
                verticalLineToRelative(9.79f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(3.7f)
                lineTo(2.85f, 4.86f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineToRelative(2f, -2f)
                close()
                moveToRelative(2.38f, 6.17f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.65f, -0.29f)
                lineToRelative(6.5f, 2.5f)
                lineToRelative(0.07f, 0.04f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.07f, 0.9f)
                lineToRelative(-6.5f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.36f, -0.94f)
                lineTo(9f, 12.2f)
                verticalLineTo(9.8f)
                lineToRelative(-2.18f, -0.83f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.29f, -0.65f)
                close()
                moveTo(10f, 11.81f)
                lineToRelative(2.1f, -0.81f)
                lineToRelative(-2.1f, -0.81f)
                verticalLineToRelative(1.62f)
                close()
                moveToRelative(0.15f, -9.66f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineTo(11f, 3.71f)
                verticalLineTo(7.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(3.7f)
                lineTo(8.85f, 4.86f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineToRelative(2f, -2f)
                close()
            }
        }.build()
        return _TextDirectionRotate90Left16!!
    }

@Suppress("ObjectPropertyName")
private var _TextDirectionRotate90Left16: ImageVector? = null
