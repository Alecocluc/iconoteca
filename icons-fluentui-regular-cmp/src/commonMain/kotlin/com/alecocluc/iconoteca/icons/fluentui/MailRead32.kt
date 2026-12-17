package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MailRead32: ImageVector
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
                moveTo(18.25f, 2.62f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -4.5f, 0f)
                lineToRelative(-9.5f, 5.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 2f, 12.02f)
                verticalLineTo(22.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 6.5f, 27f)
                horizontalLineToRelative(19f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.5f)
                verticalLineTo(12.02f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -2.25f, -3.9f)
                lineToRelative(-9.5f, -5.5f)
                close()
                moveToRelative(-3.5f, 1.73f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.5f, 0f)
                lineToRelative(9.5f, 5.5f)
                curveToRelative(0.34f, 0.2f, 0.62f, 0.47f, 0.83f, 0.78f)
                lineTo(16f, 16.86f)
                lineTo(4.42f, 10.63f)
                curveToRelative(0.21f, -0.31f, 0.49f, -0.58f, 0.83f, -0.78f)
                lineToRelative(9.5f, -5.5f)
                close()
                moveTo(4f, 12.67f)
                lineToRelative(11.53f, 6.21f)
                arcToRelative(1f, 1f, 0f, false, false, 0.94f, 0f)
                lineTo(28f, 12.68f)
                verticalLineToRelative(9.82f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-19f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4f, 22.5f)
                verticalLineToRelative(-9.83f)
                close()
            }
        }.build()
        return _MailRead32!!
    }

@Suppress("ObjectPropertyName")
private var _MailRead32: ImageVector? = null
