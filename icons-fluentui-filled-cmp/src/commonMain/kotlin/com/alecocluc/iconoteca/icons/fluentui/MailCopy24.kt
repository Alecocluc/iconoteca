package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailCopy24: ImageVector
    get() {
        if (_MailCopy24 != null) {
            return _MailCopy24!!
        }
        _MailCopy24 = ImageVector.Builder(
            name = "MailCopy24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 7.51f)
                curveToRelative(-0.9f, 0.58f, -1.5f, 1.59f, -1.5f, 2.74f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 2.9f, 2.35f, 5.25f, 5.25f, 5.25f)
                horizontalLineToRelative(9f)
                curveToRelative(1.15f, 0f, 2.16f, -0.6f, 2.74f, -1.5f)
                horizontalLineTo(6.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 3f, 16.25f)
                verticalLineTo(7.51f)
                close()
                moveToRelative(1f, 0.6f)
                verticalLineToRelative(7.64f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 3.07f, 3.24f)
                lineToRelative(0.18f, 0.01f)
                horizontalLineToRelative(11.5f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 3.24f, -3.07f)
                lineToRelative(0.01f, -0.18f)
                verticalLineTo(8.11f)
                lineToRelative(-8.65f, 4.55f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.7f, 0f)
                lineTo(4f, 8.11f)
                close()
                moveTo(18.75f, 4f)
                horizontalLineTo(7.25f)
                arcTo(3.25f, 3.25f, 0f, false, false, 4.1f, 6.47f)
                lineToRelative(8.9f, 4.68f)
                lineToRelative(8.9f, -4.68f)
                arcTo(3.25f, 3.25f, 0f, false, false, 18.94f, 4f)
                lineTo(18.75f, 4f)
                close()
            }
        }.build()
        return _MailCopy24!!
    }

@Suppress("ObjectPropertyName")
private var _MailCopy24: ImageVector? = null
