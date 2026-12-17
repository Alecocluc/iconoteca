package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailRead32: ImageVector
    get() {
        if (_MailRead32 != null) {
            return _MailRead32!!
        }
        _MailRead32 = ImageVector.Builder(
            name = "MailRead32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.75f, 2.62f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 4.5f, 0f)
                lineToRelative(9.5f, 5.5f)
                curveToRelative(0.67f, 0.39f, 1.2f, 0.92f, 1.6f, 1.56f)
                lineTo(16f, 16.86f)
                lineTo(2.65f, 9.68f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 1.6f, -1.56f)
                lineToRelative(9.5f, -5.5f)
                close()
                moveToRelative(-11.73f, 9f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -0.02f, 0.4f)
                verticalLineTo(22.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 6.5f, 27f)
                horizontalLineToRelative(19f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.5f)
                verticalLineTo(12.02f)
                curveToRelative(0f, -0.14f, 0f, -0.28f, -0.02f, -0.42f)
                lineToRelative(-13.5f, 7.28f)
                arcToRelative(1f, 1f, 0f, false, true, -0.95f, 0f)
                lineTo(2.02f, 11.61f)
                close()
            }
        }.build()
        return _MailRead32!!
    }

@Suppress("ObjectPropertyName")
private var _MailRead32: ImageVector? = null
