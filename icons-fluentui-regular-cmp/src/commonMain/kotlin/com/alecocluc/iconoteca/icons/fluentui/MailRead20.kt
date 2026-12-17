package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MailRead20: ImageVector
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
                moveTo(9.74f, 2.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.52f, 0f)
                lineToRelative(6.77f, 4.06f)
                arcTo(2f, 2f, 0f, false, true, 18f, 7.85f)
                verticalLineToRelative(6.65f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-11f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 14.5f)
                verticalLineTo(7.85f)
                arcToRelative(2f, 2f, 0f, false, true, 0.97f, -1.72f)
                lineToRelative(6.77f, -4.06f)
                close()
                moveTo(10f, 3.08f)
                lineTo(3.49f, 7f)
                lineTo(3.47f, 7f)
                lineTo(10f, 10.92f)
                lineTo(16.53f, 7f)
                horizontalLineToRelative(-0.02f)
                lineTo(10f, 3.07f)
                close()
                moveToRelative(7f, 4.8f)
                lineToRelative(-6.74f, 4.05f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.52f, 0f)
                lineTo(3f, 7.88f)
                verticalLineToRelative(6.62f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(11f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(7.88f)
                close()
            }
        }.build()
        return _MailRead20!!
    }

@Suppress("ObjectPropertyName")
private var _MailRead20: ImageVector? = null
