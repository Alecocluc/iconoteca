package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MailAllRead20: ImageVector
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
                moveTo(8.76f, 2.06f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.48f, 0f)
                lineToRelative(5.7f, 3.07f)
                arcTo(2f, 2f, 0f, false, true, 16f, 6.9f)
                verticalLineToRelative(5.6f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 12.5f)
                verticalLineTo(6.9f)
                arcToRelative(2f, 2f, 0f, false, true, 1.05f, -1.77f)
                lineToRelative(5.71f, -3.07f)
                close()
                moveToRelative(0.24f, 1f)
                lineTo(3.53f, 6.03f)
                arcToRelative(1f, 1f, 0f, false, false, -0.32f, 0.26f)
                lineTo(9f, 8.95f)
                lineToRelative(5.79f, -2.67f)
                arcToRelative(1f, 1f, 0f, false, false, -0.32f, -0.26f)
                lineTo(9f, 3.07f)
                close()
                moveToRelative(6f, 4.22f)
                lineTo(9.21f, 9.95f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.42f, 0f)
                lineTo(3f, 7.28f)
                verticalLineToRelative(5.22f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(9f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(7.28f)
                close()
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
            }
        }.build()
        return _MailAllRead20!!
    }

@Suppress("ObjectPropertyName")
private var _MailAllRead20: ImageVector? = null
