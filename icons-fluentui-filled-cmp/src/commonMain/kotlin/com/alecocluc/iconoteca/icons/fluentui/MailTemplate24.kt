package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailTemplate24: ImageVector
    get() {
        if (_MailTemplate24 != null) {
            return _MailTemplate24!!
        }
        _MailTemplate24 = ImageVector.Builder(
            name = "MailTemplate24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 5f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(11f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(-9f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(5f)
                arcToRelative(4f, 4f, 0f, false, false, 0.13f, 1f)
                horizontalLineTo(5f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineTo(5f)
                close()
                moveToRelative(3.75f, -1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(9.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-9.5f)
                close()
                moveToRelative(2f, 3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-7.5f)
                close()
                moveToRelative(-0.2f, 5.27f)
                arcTo(3f, 3f, 0f, false, true, 10f, 11f)
                horizontalLineToRelative(9f)
                arcToRelative(3f, 3f, 0f, false, true, 2.45f, 1.27f)
                lineToRelative(-6.95f, 4.35f)
                lineToRelative(-6.95f, -4.35f)
                close()
                moveTo(7f, 13.71f)
                lineTo(7f, 14f)
                verticalLineToRelative(5f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(9f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineToRelative(-5f)
                lineToRelative(-0.01f, -0.3f)
                lineToRelative(-7.1f, 4.44f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.79f, 0f)
                lineTo(7.01f, 13.7f)
                close()
            }
        }.build()
        return _MailTemplate24!!
    }

@Suppress("ObjectPropertyName")
private var _MailTemplate24: ImageVector? = null
