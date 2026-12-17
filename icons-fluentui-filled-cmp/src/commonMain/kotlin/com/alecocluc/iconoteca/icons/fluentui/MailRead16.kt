package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailRead16: ImageVector
    get() {
        if (_MailRead16 != null) {
            return _MailRead16!!
        }
        _MailRead16 = ImageVector.Builder(
            name = "MailRead16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.73f, 1.08f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.54f, 0f)
                lineToRelative(4.8f, 3.06f)
                arcToRelative(2f, 2f, 0f, false, true, 0.85f, 1.11f)
                lineTo(8f, 8.43f)
                lineTo(2.09f, 5.24f)
                arcToRelative(2f, 2f, 0f, false, true, 0.84f, -1.1f)
                lineToRelative(4.8f, -3.06f)
                close()
                moveTo(2f, 6.33f)
                verticalLineTo(11f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(6.34f)
                lineToRelative(-5.76f, 3.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.48f, 0f)
                lineTo(2f, 6.34f)
                close()
            }
        }.build()
        return _MailRead16!!
    }

@Suppress("ObjectPropertyName")
private var _MailRead16: ImageVector? = null
