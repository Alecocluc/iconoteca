package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.MailRead32: ImageVector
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
                moveTo(17.97f, 2.54f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 0f)
                lineTo(4f, 8.31f)
                arcToRelative(4f, 4f, 0f, false, false, -2f, 3.46f)
                verticalLineTo(22.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 6.5f, 27f)
                horizontalLineToRelative(19f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.5f)
                verticalLineTo(11.77f)
                arcToRelative(4f, 4f, 0f, false, false, -2f, -3.46f)
                lineTo(17.97f, 2.54f)
                close()
                moveToRelative(-3.5f, 0.87f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 0f)
                lineTo(27.5f, 9.16f)
                curveToRelative(0.5f, 0.3f, 0.9f, 0.72f, 1.16f, 1.22f)
                lineTo(16f, 17.43f)
                lineTo(3.34f, 10.39f)
                arcTo(3f, 3f, 0f, false, true, 4.5f, 9.17f)
                lineToRelative(9.98f, -5.76f)
                close()
                moveTo(3.04f, 11.36f)
                lineToRelative(12.73f, 7.08f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.48f, 0f)
                lineToRelative(12.73f, -7.07f)
                arcToRelative(3f, 3f, 0f, false, true, 0.03f, 0.4f)
                verticalLineTo(22.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -3.5f, 3.5f)
                horizontalLineToRelative(-19f)
                arcTo(3.5f, 3.5f, 0f, false, true, 3f, 22.5f)
                verticalLineTo(11.77f)
                arcToRelative(3f, 3f, 0f, false, true, 0.03f, -0.4f)
                close()
            }
        }.build()
        return _MailRead32!!
    }

@Suppress("ObjectPropertyName")
private var _MailRead32: ImageVector? = null
