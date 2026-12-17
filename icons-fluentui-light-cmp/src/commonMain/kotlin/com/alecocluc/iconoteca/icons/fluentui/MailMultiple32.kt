package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.MailMultiple32: ImageVector
    get() {
        if (_MailMultiple32 != null) {
            return _MailMultiple32!!
        }
        _MailMultiple32 = ImageVector.Builder(
            name = "MailMultiple32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(26f, 20f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(7f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(9f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(15f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineToRelative(11f)
                close()
                moveTo(7f, 6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(0.71f)
                lineToRelative(10.5f, 6.2f)
                lineTo(25f, 9.72f)
                verticalLineTo(9f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineTo(7f)
                close()
                moveToRelative(18f, 4.88f)
                lineToRelative(-10.25f, 6.05f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0f)
                lineTo(4f, 10.88f)
                verticalLineTo(20f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(15f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineToRelative(-9.12f)
                close()
                moveTo(7.35f, 26f)
                curveToRelative(0.7f, 0.62f, 1.64f, 1f, 2.65f, 1f)
                horizontalLineToRelative(12f)
                arcToRelative(7f, 7f, 0f, false, false, 7f, -7f)
                verticalLineToRelative(-7f)
                curveToRelative(0f, -1.01f, -0.38f, -1.94f, -1f, -2.65f)
                verticalLineTo(20f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(7.35f)
                close()
            }
        }.build()
        return _MailMultiple32!!
    }

@Suppress("ObjectPropertyName")
private var _MailMultiple32: ImageVector? = null
