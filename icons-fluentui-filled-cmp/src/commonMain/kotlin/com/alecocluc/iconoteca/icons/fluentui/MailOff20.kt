package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailOff20: ImageVector
    get() {
        if (_MailOff20 != null) {
            return _MailOff20!!
        }
        _MailOff20 = ImageVector.Builder(
            name = "MailOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.85f, 2.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineTo(3.5f, 4.21f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -1.48f, 2.01f)
                lineToRelative(7.98f, 4.7f)
                lineToRelative(0.13f, -0.08f)
                lineToRelative(0.73f, 0.73f)
                lineToRelative(-0.6f, 0.36f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.51f, 0f)
                lineTo(2f, 7.37f)
                verticalLineToRelative(7.13f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 17f)
                horizontalLineToRelative(11f)
                curveToRelative(0.24f, 0f, 0.47f, -0.03f, 0.7f, -0.1f)
                lineToRelative(0.95f, 0.95f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-15f, -15f)
                close()
                moveToRelative(9.8f, 8.37f)
                lineToRelative(5.09f, 5.1f)
                curveToRelative(0.17f, -0.34f, 0.26f, -0.72f, 0.26f, -1.12f)
                verticalLineTo(7.37f)
                lineToRelative(-5.35f, 3.15f)
                close()
                moveTo(6.12f, 4f)
                lineToRelative(5.8f, 5.8f)
                lineToRelative(6.06f, -3.58f)
                arcTo(2.5f, 2.5f, 0f, false, false, 15.5f, 4f)
                horizontalLineTo(6.12f)
                close()
            }
        }.build()
        return _MailOff20!!
    }

@Suppress("ObjectPropertyName")
private var _MailOff20: ImageVector? = null
