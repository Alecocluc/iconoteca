package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailEdit20: ImageVector
    get() {
        if (_MailEdit20 != null) {
            return _MailEdit20!!
        }
        _MailEdit20 = ImageVector.Builder(
            name = "MailEdit20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 6.37f)
                verticalLineToRelative(2.76f)
                arcToRelative(2.87f, 2.87f, 0f, false, false, -2.9f, 0.71f)
                lineToRelative(-4.83f, 4.83f)
                arcToRelative(3.2f, 3.2f, 0f, false, false, -0.8f, 1.33f)
                horizontalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 13.5f)
                verticalLineTo(6.37f)
                lineToRelative(7.75f, 4.56f)
                curveToRelative(0.15f, 0.1f, 0.35f, 0.1f, 0.5f, 0f)
                lineTo(18f, 6.37f)
                close()
                moveTo(15.5f, 3f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.48f, 2.22f)
                lineTo(10f, 9.92f)
                lineToRelative(-7.98f, -4.7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 3f)
                horizontalLineToRelative(11f)
                close()
                moveToRelative(-4.52f, 12.38f)
                lineToRelative(4.83f, -4.83f)
                arcToRelative(1.87f, 1.87f, 0f, true, true, 2.64f, 2.64f)
                lineToRelative(-4.83f, 4.83f)
                arcToRelative(2.2f, 2.2f, 0f, false, true, -1.02f, 0.58f)
                lineToRelative(-1.5f, 0.37f)
                arcToRelative(0.89f, 0.89f, 0f, false, true, -1.07f, -1.07f)
                lineToRelative(0.37f, -1.5f)
                curveToRelative(0.1f, -0.39f, 0.3f, -0.74f, 0.58f, -1.02f)
                close()
            }
        }.build()
        return _MailEdit20!!
    }

@Suppress("ObjectPropertyName")
private var _MailEdit20: ImageVector? = null
