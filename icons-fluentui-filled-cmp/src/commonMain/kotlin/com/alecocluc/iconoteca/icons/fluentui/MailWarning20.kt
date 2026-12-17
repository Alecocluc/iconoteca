package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailWarning20: ImageVector
    get() {
        if (_MailWarning20 != null) {
            return _MailWarning20!!
        }
        _MailWarning20 = ImageVector.Builder(
            name = "MailWarning20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(13.6f, 1.55f)
                lineToRelative(-3.5f, 7f)
                arcTo(1f, 1f, 0f, false, false, 11f, 10f)
                horizontalLineToRelative(7f)
                arcToRelative(1f, 1f, 0f, false, false, 0.9f, -1.45f)
                lineToRelative(-3.5f, -7f)
                arcToRelative(1f, 1f, 0f, false, false, -1.8f, 0f)
                close()
                moveTo(15f, 3.5f)
                verticalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                verticalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 1f, 0f)
                close()
                moveTo(14.5f, 9f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                close()
                moveToRelative(3.5f, 2f)
                horizontalLineToRelative(-6.16f)
                lineToRelative(-1.59f, 0.93f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0f)
                lineTo(2f, 7.37f)
                verticalLineToRelative(7.13f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 17f)
                horizontalLineToRelative(11f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineTo(11f)
                close()
                moveTo(9.22f, 8.1f)
                lineTo(11.27f, 4f)
                horizontalLineTo(4.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.48f, 2.22f)
                lineToRelative(7.98f, 4.7f)
                lineToRelative(0.17f, -0.1f)
                arcToRelative(2f, 2f, 0f, false, true, -0.95f, -2.72f)
                close()
            }
        }.build()
        return _MailWarning20!!
    }

@Suppress("ObjectPropertyName")
private var _MailWarning20: ImageVector? = null
