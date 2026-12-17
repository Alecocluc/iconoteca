package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MailMultiple32: ImageVector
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
                moveTo(7.5f, 7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5f, 9.42f)
                lineToRelative(9.5f, 5.43f)
                lineTo(24f, 9.42f)
                arcTo(2.5f, 2.5f, 0f, false, false, 21.5f, 7f)
                horizontalLineToRelative(-14f)
                close()
                moveTo(3f, 9.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 7.5f, 5f)
                horizontalLineToRelative(14f)
                arcTo(4.5f, 4.5f, 0f, false, true, 26f, 9.5f)
                verticalLineToRelative(10f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-14f)
                arcTo(4.5f, 4.5f, 0f, false, true, 3f, 19.5f)
                verticalLineToRelative(-10f)
                close()
                moveToRelative(21f, 10f)
                verticalLineToRelative(-7.78f)
                lineToRelative(-9f, 5.15f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 0f)
                lineToRelative(-9f, -5.15f)
                verticalLineToRelative(7.78f)
                arcTo(2.5f, 2.5f, 0f, false, false, 7.5f, 22f)
                horizontalLineToRelative(14f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                close()
                moveToRelative(-13f, 8f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -3.74f, -2f)
                horizontalLineTo(22f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 5.5f, -5.5f)
                verticalLineTo(9.26f)
                curveToRelative(1.2f, 0.8f, 2f, 2.18f, 2f, 3.74f)
                verticalLineToRelative(7f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, -7.5f, 7.5f)
                horizontalLineTo(11f)
                close()
            }
        }.build()
        return _MailMultiple32!!
    }

@Suppress("ObjectPropertyName")
private var _MailMultiple32: ImageVector? = null
