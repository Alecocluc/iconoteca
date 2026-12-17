package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailDataBar16: ImageVector
    get() {
        if (_MailDataBar16 != null) {
            return _MailDataBar16!!
        }
        _MailDataBar16 = ImageVector.Builder(
            name = "MailDataBar16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 5f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(0.2f)
                lineToRelative(-1.57f, 0.85f)
                arcToRelative(2f, 2f, 0f, false, false, -2.3f, 1.23f)
                lineTo(8f, 8.43f)
                lineTo(2f, 5.2f)
                verticalLineTo(5f)
                close()
                moveToRelative(8f, 3.5f)
                lineToRelative(-1.76f, 0.94f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.48f, 0f)
                lineTo(2f, 6.34f)
                verticalLineTo(11f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(-1f)
                arcToRelative(2f, 2f, 0f, false, true, 3f, -1.73f)
                verticalLineTo(8.49f)
                close()
                moveTo(12f, 7f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(7f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineTo(8f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                close()
                moveToRelative(3f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineToRelative(-5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                close()
                moveToRelative(-7f, 3f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineToRelative(-3f)
                close()
            }
        }.build()
        return _MailDataBar16!!
    }

@Suppress("ObjectPropertyName")
private var _MailDataBar16: ImageVector? = null
