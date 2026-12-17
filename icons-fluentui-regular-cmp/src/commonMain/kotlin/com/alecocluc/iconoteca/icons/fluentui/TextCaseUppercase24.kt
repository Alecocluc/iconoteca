package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextCaseUppercase24: ImageVector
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
                moveTo(7.7f, 3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.4f, -0.02f)
                lineToRelative(-6f, 15.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.4f, 0.54f)
                lineToRelative(1.56f, -4.02f)
                horizontalLineToRelative(7.11f)
                lineToRelative(1.42f, 4f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.42f, -0.5f)
                lineTo(7.7f, 3.5f)
                close()
                moveTo(3.85f, 14f)
                lineToRelative(3.13f, -8.1f)
                lineTo(9.84f, 14f)
                horizontalLineToRelative(-6f)
                close()
                moveTo(14.75f, 3.25f)
                arcTo(0.75f, 0.75f, 0f, false, false, 14f, 4f)
                verticalLineToRelative(15.25f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(4.13f)
                arcToRelative(4.63f, 4.63f, 0f, false, false, 2f, -8.8f)
                arcTo(4.5f, 4.5f, 0f, false, false, 18f, 3.26f)
                horizontalLineToRelative(-3.25f)
                close()
                moveTo(21f, 7.75f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineToRelative(-2.5f)
                verticalLineToRelative(-6f)
                horizontalLineTo(18f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                close()
                moveTo(18.87f, 18.5f)
                horizontalLineTo(15.5f)
                verticalLineToRelative(-6.25f)
                horizontalLineToRelative(3.38f)
                arcToRelative(3.12f, 3.12f, 0f, true, true, 0f, 6.25f)
                close()
            }
        }.build()
        return _TextCaseUppercase24!!
    }

@Suppress("ObjectPropertyName")
private var _TextCaseUppercase24: ImageVector? = null
