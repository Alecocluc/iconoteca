package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MailTemplate32: ImageVector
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
                moveToRelative(-4.47f, 9.85f)
                arcToRelative(1f, 1f, 0f, false, true, -1.06f, 0f)
                lineTo(13f, 20.45f)
                verticalLineToRelative(5.05f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, 2.5f)
                horizontalLineToRelative(10f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-5.05f)
                lineToRelative(-6.97f, 4.4f)
                close()
                moveTo(22.5f, 2f)
                arcTo(4.5f, 4.5f, 0f, false, true, 27f, 6.5f)
                verticalLineToRelative(7.19f)
                arcToRelative(6f, 6f, 0f, false, false, -1.2f, -0.18f)
                lineToRelative(-0.3f, -0.01f)
                horizontalLineTo(25f)
                verticalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 22.5f, 4f)
                horizontalLineToRelative(-16f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4f, 6.5f)
                verticalLineToRelative(16f)
                arcTo(2.5f, 2.5f, 0f, false, false, 6.5f, 25f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 0.52f, 0.07f, 1.02f, 0.19f, 1.5f)
                horizontalLineTo(6.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 2f, 22.5f)
                verticalLineToRelative(-16f)
                arcTo(4.5f, 4.5f, 0f, false, true, 6.5f, 2f)
                horizontalLineToRelative(16f)
                close()
                moveToRelative(-7f, 15f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.18f, 1.28f)
                lineToRelative(7.18f, 4.54f)
                lineToRelative(7.18f, -4.54f)
                arcTo(2.5f, 2.5f, 0f, false, false, 25.5f, 17f)
                horizontalLineToRelative(-10f)
                close()
                moveToRelative(5.5f, -6f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-9f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(9f)
                close()
                moveToRelative(0f, -4f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(8f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                horizontalLineToRelative(13f)
                close()
            }
        }.build()
        return _MailTemplate32!!
    }

@Suppress("ObjectPropertyName")
private var _MailTemplate32: ImageVector? = null
