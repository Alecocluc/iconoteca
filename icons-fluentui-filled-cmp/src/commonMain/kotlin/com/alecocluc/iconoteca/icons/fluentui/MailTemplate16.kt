package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailTemplate16: ImageVector
    get() {
        if (_MailTemplate16 != null) {
            return _MailTemplate16!!
        }
        _MailTemplate16 = ImageVector.Builder(
            name = "MailTemplate16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 2f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 4.5f)
                verticalLineToRelative(6f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 13f)
                horizontalLineTo(5f)
                verticalLineTo(9.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 7.5f, 7f)
                horizontalLineTo(13f)
                verticalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 10.5f, 2f)
                horizontalLineToRelative(-6f)
                close()
                moveToRelative(0f, 2.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveTo(6f, 9.43f)
                curveTo(6.04f, 8.63f, 6.7f, 8f, 7.5f, 8f)
                horizontalLineToRelative(6f)
                curveToRelative(0.8f, 0f, 1.46f, 0.63f, 1.5f, 1.43f)
                lineToRelative(-4.5f, 2.5f)
                lineTo(6f, 9.43f)
                close()
                moveToRelative(4.74f, 3.5f)
                lineTo(15f, 10.58f)
                verticalLineToRelative(2.93f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-6f)
                arcTo(1.5f, 1.5f, 0f, false, true, 6f, 13.5f)
                verticalLineToRelative(-2.93f)
                lineToRelative(4.26f, 2.37f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.48f, 0f)
                close()
            }
        }.build()
        return _MailTemplate16!!
    }

@Suppress("ObjectPropertyName")
private var _MailTemplate16: ImageVector? = null
