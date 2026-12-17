package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextCaseUppercase16: ImageVector
    get() {
        if (_TextCaseUppercase16 != null) {
            return _TextCaseUppercase16!!
        }
        _TextCaseUppercase16 = ImageVector.Builder(
            name = "TextCaseUppercase16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 2.25f)
                curveToRelative(0.31f, 0f, 0.6f, 0.2f, 0.7f, 0.5f)
                lineToRelative(3.5f, 9.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.4f, 0.5f)
                lineToRelative(-0.93f, -2.5f)
                horizontalLineTo(2.63f)
                lineToRelative(-0.93f, 2.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.4f, -0.5f)
                lineToRelative(3.5f, -9.5f)
                curveToRelative(0.1f, -0.3f, 0.39f, -0.5f, 0.7f, -0.5f)
                close()
                moveToRelative(0f, 2.92f)
                lineTo(3.18f, 8.75f)
                horizontalLineToRelative(2.64f)
                lineTo(4.5f, 5.17f)
                close()
                moveToRelative(5.25f, -2.92f)
                arcTo(0.75f, 0.75f, 0f, false, false, 9f, 3f)
                verticalLineToRelative(9.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(2.5f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 1.57f, -6.1f)
                arcToRelative(3f, 3f, 0f, false, false, -2.32f, -4.9f)
                horizontalLineTo(9.75f)
                close()
                moveToRelative(3.25f, 3f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(1f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                close()
                moveToRelative(-0.75f, 6.5f)
                horizontalLineTo(10.5f)
                verticalLineToRelative(-3.5f)
                horizontalLineToRelative(1.75f)
                arcToRelative(1.75f, 1.75f, 0f, true, true, 0f, 3.5f)
                close()
            }
        }.build()
        return _TextCaseUppercase16!!
    }

@Suppress("ObjectPropertyName")
private var _TextCaseUppercase16: ImageVector? = null
