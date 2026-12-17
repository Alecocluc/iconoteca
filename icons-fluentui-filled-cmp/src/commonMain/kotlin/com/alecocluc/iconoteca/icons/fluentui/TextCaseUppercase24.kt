package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextCaseUppercase24: ImageVector
    get() {
        if (_TextCaseUppercase24 != null) {
            return _TextCaseUppercase24!!
        }
        _TextCaseUppercase24 = ImageVector.Builder(
            name = "TextCaseUppercase24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 3f)
                horizontalLineToRelative(-3f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(15.25f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(3.88f)
                arcToRelative(4.87f, 4.87f, 0f, false, false, 2.43f, -9.1f)
                arcTo(4.74f, 4.74f, 0f, false, false, 18f, 3f)
                close()
                moveToRelative(0f, 7.5f)
                horizontalLineToRelative(-2f)
                verticalLineTo(5f)
                horizontalLineToRelative(2f)
                arcToRelative(2.75f, 2.75f, 0f, true, true, 0f, 5.5f)
                close()
                moveToRelative(-2f, 7.75f)
                verticalLineTo(12.5f)
                horizontalLineToRelative(2.88f)
                arcToRelative(2.88f, 2.88f, 0f, false, true, 0f, 5.75f)
                horizontalLineTo(16f)
                close()
                moveTo(7.26f, 3f)
                arcToRelative(1f, 1f, 0f, false, true, 0.93f, 0.66f)
                lineToRelative(5.5f, 15.25f)
                arcToRelative(1f, 1f, 0f, false, true, -1.88f, 0.68f)
                lineTo(10.51f, 16f)
                horizontalLineTo(3.8f)
                lineToRelative(-1.35f, 3.6f)
                arcToRelative(1f, 1f, 0f, false, true, -1.88f, -0.7f)
                lineTo(6.31f, 3.65f)
                arcTo(1f, 1f, 0f, false, true, 7.26f, 3f)
                close()
                moveTo(4.55f, 14f)
                horizontalLineToRelative(5.24f)
                lineTo(7.23f, 6.89f)
                lineTo(4.55f, 14f)
                close()
            }
        }.build()
        return _TextCaseUppercase24!!
    }

@Suppress("ObjectPropertyName")
private var _TextCaseUppercase24: ImageVector? = null
