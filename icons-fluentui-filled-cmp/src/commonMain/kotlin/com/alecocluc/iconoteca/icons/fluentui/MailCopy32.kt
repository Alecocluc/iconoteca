package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailCopy32: ImageVector
    get() {
        if (_MailCopy32 != null) {
            return _MailCopy32!!
        }
        _MailCopy32 = ImageVector.Builder(
            name = "MailCopy32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.5f, 5f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -4.37f, 3.43f)
                lineTo(18f, 14.86f)
                lineToRelative(11.87f, -6.43f)
                arcTo(4.5f, 4.5f, 0f, false, false, 25.5f, 5f)
                horizontalLineToRelative(-15f)
                close()
                moveTo(6f, 19.5f)
                verticalLineToRelative(-8.86f)
                lineToRelative(11.52f, 6.24f)
                arcToRelative(1f, 1f, 0f, false, false, 0.96f, 0f)
                lineTo(30f, 10.64f)
                verticalLineToRelative(8.86f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-15f)
                arcTo(4.5f, 4.5f, 0f, false, true, 6f, 19.5f)
                close()
                moveTo(4f, 9.76f)
                curveToRelative(-1.2f, 0.8f, -2f, 2.18f, -2f, 3.74f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 4.7f, 3.8f, 8.5f, 8.5f, 8.5f)
                horizontalLineToRelative(11f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 3.74f, -2f)
                horizontalLineTo(10.5f)
                arcTo(6.5f, 6.5f, 0f, false, true, 4f, 19.5f)
                verticalLineTo(9.76f)
                close()
            }
        }.build()
        return _MailCopy32!!
    }

@Suppress("ObjectPropertyName")
private var _MailCopy32: ImageVector? = null
