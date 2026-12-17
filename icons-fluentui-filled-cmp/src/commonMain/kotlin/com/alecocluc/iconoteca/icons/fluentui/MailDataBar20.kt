package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailDataBar20: ImageVector
    get() {
        if (_MailDataBar20 != null) {
            return _MailDataBar20!!
        }
        _MailDataBar20 = ImageVector.Builder(
            name = "MailDataBar20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 7.37f)
                verticalLineTo(11f)
                curveToRelative(-0.36f, 0f, -0.7f, 0.1f, -1f, 0.27f)
                verticalLineTo(11f)
                arcToRelative(2f, 2f, 0f, false, false, -1.78f, -1.99f)
                lineTo(18f, 7.37f)
                close()
                moveTo(4.5f, 17f)
                horizontalLineTo(10f)
                verticalLineToRelative(-2f)
                arcToRelative(2f, 2f, 0f, false, true, 3f, -1.73f)
                verticalLineTo(11f)
                arcToRelative(2f, 2f, 0f, false, true, 0.16f, -0.78f)
                lineToRelative(-2.9f, 1.71f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.51f, 0f)
                lineTo(2f, 7.37f)
                verticalLineToRelative(7.13f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 17f)
                close()
                moveToRelative(11f, -13f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.48f, 2.22f)
                lineTo(10f, 10.92f)
                lineToRelative(-7.98f, -4.7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 4f)
                horizontalLineToRelative(11f)
                close()
                moveToRelative(-0.5f, 6f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(7f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineToRelative(-7f)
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
        return _MailDataBar20!!
    }

@Suppress("ObjectPropertyName")
private var _MailDataBar20: ImageVector? = null
