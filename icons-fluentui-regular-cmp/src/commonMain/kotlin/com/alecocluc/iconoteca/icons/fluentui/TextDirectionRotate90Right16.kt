package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextDirectionRotate90Right16: ImageVector
    get() {
        if (_TextDirectionRotate90Right16 != null) {
            return _TextDirectionRotate90Right16!!
        }
        _TextDirectionRotate90Right16 = ImageVector.Builder(
            name = "TextDirectionRotate90Right16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 2f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(9.8f)
                lineToRelative(1.15f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.7f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.7f)
                lineTo(4f, 12.29f)
                verticalLineTo(2.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveToRelative(6f, 6f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(3.8f)
                lineToRelative(1.15f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.7f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.7f)
                lineTo(10f, 12.29f)
                verticalLineTo(8.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveTo(6.53f, 2.32f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.65f, -0.29f)
                lineToRelative(6.5f, 2.5f)
                lineToRelative(0.07f, 0.04f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.07f, 0.9f)
                lineToRelative(-6.5f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.36f, -0.94f)
                lineTo(9f, 6.2f)
                verticalLineTo(3.8f)
                lineToRelative(-2.18f, -0.83f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.29f, -0.65f)
                close()
                moveTo(10f, 5.81f)
                lineTo(12.1f, 5f)
                lineTo(10f, 4.19f)
                verticalLineTo(5.8f)
                close()
            }
        }.build()
        return _TextDirectionRotate90Right16!!
    }

@Suppress("ObjectPropertyName")
private var _TextDirectionRotate90Right16: ImageVector? = null
