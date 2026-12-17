package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MailClock32: ImageVector
    get() {
        if (_MailClock32 != null) {
            return _MailClock32!!
        }
        _MailClock32 = ImageVector.Builder(
            name = "MailClock32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23f, 16.5f)
                arcToRelative(7.5f, 7.5f, 0f, true, true, 0f, -15f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 0f, 15f)
                close()
                moveTo(22.75f, 4f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(4.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(23.5f)
                verticalLineTo(4.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                close()
                moveTo(6.5f, 5f)
                horizontalLineToRelative(8.44f)
                curveToRelative(-0.32f, 0.63f, -0.56f, 1.3f, -0.72f, 2f)
                horizontalLineTo(6.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4f, 9.5f)
                verticalLineToRelative(0.9f)
                lineToRelative(12f, 6.46f)
                lineToRelative(1.45f, -0.78f)
                arcToRelative(9f, 9f, 0f, false, false, 2f, 1.2f)
                lineToRelative(-2.98f, 1.6f)
                arcToRelative(1f, 1f, 0f, false, true, -0.94f, 0f)
                lineTo(4f, 12.68f)
                verticalLineToRelative(9.82f)
                arcTo(2.5f, 2.5f, 0f, false, false, 6.5f, 25f)
                horizontalLineToRelative(19f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-6.02f)
                arcToRelative(9.05f, 9.05f, 0f, false, false, 2f, -1.82f)
                verticalLineToRelative(7.84f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-19f)
                arcTo(4.5f, 4.5f, 0f, false, true, 2f, 22.5f)
                verticalLineToRelative(-13f)
                arcTo(4.5f, 4.5f, 0f, false, true, 6.5f, 5f)
                close()
            }
        }.build()
        return _MailClock32!!
    }

@Suppress("ObjectPropertyName")
private var _MailClock32: ImageVector? = null
