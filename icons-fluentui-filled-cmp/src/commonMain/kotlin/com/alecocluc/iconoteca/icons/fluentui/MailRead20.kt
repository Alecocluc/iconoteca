package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailRead20: ImageVector
    get() {
        if (_MailRead20 != null) {
            return _MailRead20!!
        }
        _MailRead20 = ImageVector.Builder(
            name = "MailRead20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.26f, 1.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.52f, 0f)
                lineTo(2.97f, 5.13f)
                arcToRelative(2f, 2f, 0f, false, false, -0.4f, 0.32f)
                lineTo(10f, 9.92f)
                lineToRelative(7.43f, -4.46f)
                arcToRelative(2f, 2f, 0f, false, false, -0.4f, -0.33f)
                lineToRelative(-6.77f, -4.06f)
                close()
                moveToRelative(7.67f, 5.26f)
                lineToRelative(-7.67f, 4.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.52f, 0f)
                lineToRelative(-7.67f, -4.6f)
                arcToRelative(2f, 2f, 0f, false, false, -0.07f, 0.52f)
                verticalLineToRelative(6.65f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 16f)
                horizontalLineToRelative(11f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineTo(6.85f)
                arcToRelative(2f, 2f, 0f, false, false, -0.07f, -0.52f)
                close()
            }
        }.build()
        return _MailRead20!!
    }

@Suppress("ObjectPropertyName")
private var _MailRead20: ImageVector? = null
