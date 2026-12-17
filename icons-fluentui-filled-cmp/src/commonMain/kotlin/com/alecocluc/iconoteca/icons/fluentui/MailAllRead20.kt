package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailAllRead20: ImageVector
    get() {
        if (_MailAllRead20 != null) {
            return _MailAllRead20!!
        }
        _MailAllRead20 = ImageVector.Builder(
            name = "MailAllRead20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.5f, 17f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2f, -1f)
                horizontalLineToRelative(9f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3.5f, -3.5f)
                verticalLineToRelative(-6f)
                curveToRelative(0.6f, 0.46f, 1f, 1.18f, 1f, 2f)
                verticalLineToRelative(4f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-7f)
                close()
                moveTo(9.24f, 2.06f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.48f, 0f)
                lineToRelative(-5.7f, 3.07f)
                arcToRelative(2f, 2f, 0f, false, false, -0.76f, 0.71f)
                lineToRelative(0.42f, 0.2f)
                lineTo(9f, 8.95f)
                lineToRelative(6.28f, -2.89f)
                lineToRelative(0.41f, -0.22f)
                arcToRelative(2f, 2f, 0f, false, false, -0.74f, -0.7f)
                lineTo(9.24f, 2.06f)
                close()
                moveTo(16f, 6.8f)
                lineToRelative(-0.26f, 0.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.03f, 0.01f)
                lineToRelative(-6.5f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.42f, 0f)
                lineToRelative(-6.5f, -3f)
                horizontalLineToRelative(-0.01f)
                lineTo(2f, 6.8f)
                verticalLineTo(12.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 15f)
                horizontalLineToRelative(9f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineTo(6.8f)
                close()
            }
        }.build()
        return _MailAllRead20!!
    }

@Suppress("ObjectPropertyName")
private var _MailAllRead20: ImageVector? = null
