package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.MailTemplate32: ImageVector
    get() {
        if (_MailTemplate32 != null) {
            return _MailTemplate32!!
        }
        _MailTemplate32 = ImageVector.Builder(
            name = "MailTemplate32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(25.5f, 15f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 4.5f, 4.5f)
                verticalLineToRelative(6f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-10f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, -4.5f)
                verticalLineToRelative(-6f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 4.5f, -4.5f)
                horizontalLineToRelative(10f)
                close()
                moveToRelative(-4.74f, 9.42f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.53f, 0f)
                lineToRelative(-8.22f, -5.19f)
                lineToRelative(-0.01f, 0.27f)
                verticalLineToRelative(6f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3.5f, 3.5f)
                horizontalLineToRelative(10f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3.5f, -3.5f)
                verticalLineToRelative(-6f)
                lineToRelative(-0.01f, -0.27f)
                lineToRelative(-8.23f, 5.2f)
                close()
                moveToRelative(1.97f, -22.41f)
                arcTo(4.5f, 4.5f, 0f, false, true, 27f, 6.5f)
                verticalLineToRelative(7.19f)
                arcToRelative(5.98f, 5.98f, 0f, false, false, -1f, -0.17f)
                verticalLineTo(6.5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 22.68f, 3f)
                horizontalLineTo(6.5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 3f, 6.5f)
                verticalLineToRelative(16.18f)
                arcTo(3.5f, 3.5f, 0f, false, false, 6.5f, 26f)
                horizontalLineToRelative(3.02f)
                curveToRelative(0.03f, 0.34f, 0.09f, 0.68f, 0.17f, 1f)
                horizontalLineTo(6.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 2f, 22.73f)
                verticalLineTo(6.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 6.5f, 2f)
                horizontalLineToRelative(16.23f)
                close()
                moveTo(15.5f, 16f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -3.25f, 2.2f)
                lineToRelative(8.25f, 5.2f)
                lineToRelative(8.25f, -5.2f)
                arcTo(3.5f, 3.5f, 0f, false, false, 25.5f, 16f)
                horizontalLineToRelative(-10f)
                close()
                moveToRelative(6f, -5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-10f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(10f)
                close()
                moveToRelative(0f, -4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-14f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(14f)
                close()
            }
        }.build()
        return _MailTemplate32!!
    }

@Suppress("ObjectPropertyName")
private var _MailTemplate32: ImageVector? = null
