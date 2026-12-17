package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.MailCopy32: ImageVector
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
                moveTo(9.5f, 5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 5f, 9.5f)
                verticalLineToRelative(11f)
                arcTo(4.5f, 4.5f, 0f, false, false, 9.5f, 25f)
                horizontalLineToRelative(16f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.5f)
                verticalLineToRelative(-11f)
                arcTo(4.5f, 4.5f, 0f, false, false, 25.5f, 5f)
                horizontalLineToRelative(-16f)
                close()
                moveTo(6f, 9.5f)
                arcTo(3.5f, 3.5f, 0f, false, true, 9.5f, 6f)
                horizontalLineToRelative(16f)
                arcTo(3.5f, 3.5f, 0f, false, true, 29f, 9.5f)
                verticalLineToRelative(0.2f)
                lineToRelative(-11.5f, 6.23f)
                lineTo(6f, 9.7f)
                verticalLineToRelative(-0.2f)
                close()
                moveToRelative(0f, 1.34f)
                lineToRelative(11.26f, 6.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.48f, 0f)
                lineTo(29f, 10.84f)
                verticalLineToRelative(9.66f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -3.5f, 3.5f)
                horizontalLineToRelative(-16f)
                arcTo(3.5f, 3.5f, 0f, false, true, 6f, 20.5f)
                verticalLineToRelative(-9.66f)
                close()
                moveTo(2f, 12.5f)
                curveToRelative(0f, -1.07f, 0.37f, -2.06f, 1f, -2.83f)
                verticalLineTo(20.5f)
                arcTo(6.5f, 6.5f, 0f, false, false, 9.5f, 27f)
                horizontalLineToRelative(15.83f)
                curveToRelative(-0.77f, 0.63f, -1.76f, 1f, -2.83f, 1f)
                horizontalLineToRelative(-13f)
                arcTo(7.5f, 7.5f, 0f, false, true, 2f, 20.5f)
                verticalLineToRelative(-8f)
                close()
            }
        }.build()
        return _MailCopy32!!
    }

@Suppress("ObjectPropertyName")
private var _MailCopy32: ImageVector? = null
