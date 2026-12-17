package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailTemplate32: ImageVector
    get() {
        if (_MailTemplate32 != null) {
            return _MailTemplate32!!
        }
        _MailTemplate32 = ImageVector.Builder(
            name = "MailTemplate32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(30f, 19.5f)
                verticalLineToRelative(6f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-10f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, -4.5f)
                verticalLineToRelative(-6f)
                lineToRelative(0.01f, -0.31f)
                lineToRelative(8.96f, 5.66f)
                arcToRelative(1f, 1f, 0f, false, false, 1.06f, 0f)
                lineTo(30f, 19.19f)
                lineToRelative(0.01f, 0.31f)
                close()
                moveTo(22.5f, 2f)
                arcTo(4.5f, 4.5f, 0f, false, true, 27f, 6.5f)
                verticalLineToRelative(7.19f)
                arcToRelative(6f, 6f, 0f, false, false, -1.2f, -0.18f)
                lineToRelative(-0.3f, -0.01f)
                horizontalLineToRelative(-10f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 0.52f, 0.07f, 1.02f, 0.19f, 1.5f)
                horizontalLineTo(6.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 2f, 22.5f)
                verticalLineToRelative(-16f)
                arcTo(4.5f, 4.5f, 0f, false, true, 6.5f, 2f)
                horizontalLineToRelative(16f)
                close()
                moveToRelative(3f, 13f)
                curveToRelative(1.65f, 0f, 3.1f, 0.89f, 3.87f, 2.21f)
                lineToRelative(-8.87f, 5.6f)
                lineToRelative(-8.88f, -5.6f)
                arcTo(4.5f, 4.5f, 0f, false, true, 15.5f, 15f)
                horizontalLineToRelative(10f)
                close()
                moveTo(12f, 10f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(9f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-9f)
                close()
                moveTo(8f, 6f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                horizontalLineToRelative(13f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(8f)
                close()
            }
        }.build()
        return _MailTemplate32!!
    }

@Suppress("ObjectPropertyName")
private var _MailTemplate32: ImageVector? = null
