package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextClearFormatting32: ImageVector
    get() {
        if (_TextClearFormatting32 != null) {
            return _TextClearFormatting32!!
        }
        _TextClearFormatting32 = ImageVector.Builder(
            name = "TextClearFormatting32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(22.5f, 27.91f)
                lineToRelative(-0.09f, 0.09f)
                horizontalLineTo(27f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-8.08f)
                arcToRelative(3.4f, 3.4f, 0f, false, true, -2.34f, -1f)
                lineToRelative(-2.57f, -2.58f)
                arcToRelative(3.42f, 3.42f, 0f, false, true, 0f, -4.84f)
                lineToRelative(1.08f, -1.08f)
                lineToRelative(7.41f, 7.41f)
                close()
                moveToRelative(-0.92f, -13.9f)
                arcToRelative(3.42f, 3.42f, 0f, false, true, 4.84f, 0f)
                lineTo(29f, 16.57f)
                arcToRelative(3.42f, 3.42f, 0f, false, true, 0f, 4.84f)
                lineTo(23.9f, 26.5f)
                lineTo(16.5f, 19.1f)
                lineTo(21.58f, 14f)
                close()
                moveTo(8.5f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 0.93f, 0.63f)
                lineToRelative(5.5f, 14f)
                arcToRelative(1f, 1f, 0f, false, true, -1.86f, 0.74f)
                lineTo(11.75f, 14f)
                horizontalLineToRelative(-6.5f)
                lineToRelative(-1.32f, 3.37f)
                arcToRelative(1f, 1f, 0f, false, true, -1.86f, -0.74f)
                lineToRelative(5.5f, -14f)
                curveToRelative(0.18f, -0.36f, 0.5f, -0.63f, 0.93f, -0.63f)
                close()
                moveTo(18f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(5.1f)
                arcTo(4.66f, 4.66f, 0f, false, true, 22f, 7f)
                curveToRelative(2.87f, 0f, 5f, 2.58f, 5f, 5.5f)
                verticalLineToRelative(0.02f)
                arcToRelative(4.89f, 4.89f, 0f, false, false, -2.1f, -0.93f)
                curveTo(24.54f, 10.03f, 23.3f, 9f, 22f, 9f)
                curveToRelative(-1.55f, 0f, -3f, 1.45f, -3f, 3.5f)
                curveToRelative(0f, 0.6f, 0.12f, 1.15f, 0.34f, 1.62f)
                lineTo(17f, 16.46f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
                moveTo(6.04f, 12f)
                horizontalLineToRelative(4.92f)
                lineTo(8.5f, 5.73f)
                lineTo(6.04f, 12f)
                close()
            }
        }.build()
        return _TextClearFormatting32!!
    }

@Suppress("ObjectPropertyName")
private var _TextClearFormatting32: ImageVector? = null
