package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MailEdit20: ImageVector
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
                moveTo(15.5f, 3f)
                arcTo(2.5f, 2.5f, 0f, false, true, 18f, 5.5f)
                verticalLineToRelative(3.63f)
                curveToRelative(-0.32f, -0.1f, -0.66f, -0.14f, -1f, -0.13f)
                verticalLineTo(6.96f)
                lineToRelative(-6.75f, 3.97f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.42f, 0.04f)
                lineToRelative(-0.08f, -0.04f)
                lineTo(3f, 6.96f)
                verticalLineToRelative(6.54f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(5.48f)
                curveToRelative(-0.22f, 0.3f, -0.4f, 0.64f, -0.5f, 1f)
                horizontalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 13.5f)
                verticalLineToRelative(-8f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 3f)
                horizontalLineToRelative(11f)
                close()
                moveToRelative(0f, 1f)
                horizontalLineToRelative(-11f)
                curveTo(3.67f, 4f, 3f, 4.67f, 3f, 5.5f)
                verticalLineToRelative(0.3f)
                lineToRelative(7f, 4.12f)
                lineToRelative(7f, -4.12f)
                verticalLineToRelative(-0.3f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                close()
                moveToRelative(-4.52f, 11.38f)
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
