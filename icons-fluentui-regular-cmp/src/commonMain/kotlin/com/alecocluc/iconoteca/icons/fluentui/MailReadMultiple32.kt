package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MailReadMultiple32: ImageVector
    get() {
        if (_MailReadMultiple32 != null) {
            return _MailReadMultiple32!!
        }
        _MailReadMultiple32 = ImageVector.Builder(
            name = "MailReadMultiple32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 3.13f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 0f)
                lineToRelative(9.49f, 5.43f)
                arcToRelative(3f, 3f, 0f, false, true, 1.51f, 2.6f)
                verticalLineToRelative(8.34f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-14f)
                arcTo(4.5f, 4.5f, 0f, false, true, 3f, 19.5f)
                verticalLineToRelative(-8.34f)
                arcToRelative(3f, 3f, 0f, false, true, 1.51f, -2.6f)
                lineToRelative(9.5f, -5.43f)
                close()
                moveTo(6.02f, 10f)
                lineToRelative(8.48f, 4.85f)
                lineTo(22.98f, 10f)
                lineTo(14.5f, 5.15f)
                lineTo(6.02f, 10f)
                close()
                moveTo(24f, 11.72f)
                lineToRelative(-9f, 5.15f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 0f)
                lineToRelative(-9f, -5.15f)
                verticalLineToRelative(7.78f)
                arcTo(2.5f, 2.5f, 0f, false, false, 7.5f, 22f)
                horizontalLineToRelative(14f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-7.78f)
                close()
                moveTo(11f, 27.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -3.74f, -2f)
                horizontalLineTo(22.5f)
                arcToRelative(5f, 5f, 0f, false, false, 5f, -5f)
                verticalLineTo(10.28f)
                lineToRelative(0.49f, 0.28f)
                arcToRelative(3f, 3f, 0f, false, true, 1.51f, 2.6f)
                verticalLineToRelative(7.34f)
                arcToRelative(7f, 7f, 0f, false, true, -7f, 7f)
                horizontalLineTo(11f)
                close()
            }
        }.build()
        return _MailReadMultiple32!!
    }

@Suppress("ObjectPropertyName")
private var _MailReadMultiple32: ImageVector? = null
