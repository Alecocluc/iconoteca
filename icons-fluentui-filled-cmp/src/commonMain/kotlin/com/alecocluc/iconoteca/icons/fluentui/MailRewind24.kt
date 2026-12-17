package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailRewind24: ImageVector
    get() {
        if (_MailRewind24 != null) {
            return _MailRewind24!!
        }
        _MailRewind24 = ImageVector.Builder(
            name = "MailRewind24",
            defaultWidth = 25.dp,
            defaultHeight = 24.dp,
            viewportWidth = 25f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 9f)
                verticalLineTo(6.83f)
                lineToRelative(3.34f, 2.92f)
                arcTo(1f, 1f, 0f, false, false, 24f, 9f)
                verticalLineTo(2f)
                arcToRelative(1f, 1f, 0f, false, false, -1.66f, -0.75f)
                lineTo(19f, 4.17f)
                verticalLineTo(2f)
                arcToRelative(1f, 1f, 0f, false, false, -1.66f, -0.75f)
                lineToRelative(-4f, 3.5f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 1.5f)
                lineToRelative(4f, 3.5f)
                arcTo(1f, 1f, 0f, false, false, 19f, 9f)
                close()
                moveToRelative(-6.32f, -2f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, -3f)
                horizontalLineTo(5.06f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, -3.04f, 2.92f)
                lineTo(12f, 12.15f)
                lineTo(16.1f, 10f)
                lineToRelative(-3.42f, -3f)
                close()
                moveToRelative(9f, 3.5f)
                lineToRelative(-1.23f, -1.08f)
                lineToRelative(-0.58f, 0.3f)
                arcToRelative(2.02f, 2.02f, 0f, false, true, -2.34f, 1.23f)
                lineToRelative(-5.18f, 2.71f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.7f, 0f)
                lineTo(2f, 8.61f)
                verticalLineToRelative(8.32f)
                arcTo(3.25f, 3.25f, 0f, false, false, 5.26f, 20f)
                horizontalLineToRelative(13.68f)
                arcTo(3.25f, 3.25f, 0f, false, false, 22f, 16.74f)
                verticalLineToRelative(-6.02f)
                lineToRelative(-0.31f, -0.22f)
                close()
            }
        }.build()
        return _MailRewind24!!
    }

@Suppress("ObjectPropertyName")
private var _MailRewind24: ImageVector? = null
