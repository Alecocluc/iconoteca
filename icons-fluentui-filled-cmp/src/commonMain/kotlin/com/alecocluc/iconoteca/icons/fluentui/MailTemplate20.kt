package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailTemplate20: ImageVector
    get() {
        if (_MailTemplate20 != null) {
            return _MailTemplate20!!
        }
        _MailTemplate20 = ImageVector.Builder(
            name = "MailTemplate20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 2f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 4.5f)
                verticalLineToRelative(9f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 16f)
                horizontalLineToRelative(1.54f)
                arcToRelative(3.53f, 3.53f, 0f, false, true, -0.04f, -0.5f)
                verticalLineToRelative(-4f)
                arcTo(3.5f, 3.5f, 0f, false, true, 9.5f, 8f)
                horizontalLineToRelative(6f)
                curveToRelative(0.17f, 0f, 0.34f, 0.01f, 0.5f, 0.04f)
                verticalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 13.5f, 2f)
                horizontalLineToRelative(-9f)
                close()
                moveTo(5f, 4.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveToRelative(2f, 2f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveToRelative(5.5f, 7.2f)
                lineToRelative(-5.3f, -3.17f)
                arcTo(2.5f, 2.5f, 0f, false, true, 9.5f, 9f)
                horizontalLineToRelative(6f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.3f, 1.53f)
                lineToRelative(-5.3f, 3.17f)
                close()
                moveToRelative(0.26f, 1f)
                lineTo(18f, 11.59f)
                verticalLineToRelative(3.92f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-6f)
                arcTo(2.5f, 2.5f, 0f, false, true, 7f, 15.5f)
                verticalLineToRelative(-3.92f)
                lineToRelative(5.24f, 3.13f)
                curveToRelative(0.16f, 0.1f, 0.36f, 0.1f, 0.52f, 0f)
                close()
            }
        }.build()
        return _MailTemplate20!!
    }

@Suppress("ObjectPropertyName")
private var _MailTemplate20: ImageVector? = null
