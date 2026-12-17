package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailList20: ImageVector
    get() {
        if (_MailList20 != null) {
            return _MailList20!!
        }
        _MailList20 = ImageVector.Builder(
            name = "MailList20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.5f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-6f)
                close()
                moveToRelative(0f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-6f)
                close()
                moveToRelative(0f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-6f)
                close()
                moveToRelative(-7f, -2f)
                horizontalLineToRelative(5.59f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0.3f, 1.5f)
                arcTo(1.5f, 1.5f, 0f, false, false, 11.5f, 8f)
                horizontalLineToRelative(3.45f)
                lineTo(10f, 10.92f)
                lineToRelative(-7.98f, -4.7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 4f)
                close()
                moveToRelative(5.75f, 7.93f)
                lineTo(16.93f, 8f)
                horizontalLineToRelative(0.57f)
                curveToRelative(0.18f, 0f, 0.34f, -0.03f, 0.5f, -0.09f)
                verticalLineToRelative(6.59f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-11f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 14.5f)
                verticalLineTo(7.37f)
                lineToRelative(7.75f, 4.56f)
                curveToRelative(0.15f, 0.1f, 0.35f, 0.1f, 0.5f, 0f)
                close()
            }
        }.build()
        return _MailList20!!
    }

@Suppress("ObjectPropertyName")
private var _MailList20: ImageVector? = null
