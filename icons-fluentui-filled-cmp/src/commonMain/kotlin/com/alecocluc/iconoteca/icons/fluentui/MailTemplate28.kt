package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailTemplate28: ImageVector
    get() {
        if (_MailTemplate28 != null) {
            return _MailTemplate28!!
        }
        _MailTemplate28 = ImageVector.Builder(
            name = "MailTemplate28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(26f, 22.25f)
                arcTo(3.75f, 3.75f, 0f, false, true, 22.25f, 26f)
                horizontalLineToRelative(-8.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 10f, 22.25f)
                verticalLineToRelative(-5.47f)
                lineToRelative(7.61f, 4.61f)
                lineToRelative(0.1f, 0.05f)
                curveToRelative(0.21f, 0.1f, 0.47f, 0.08f, 0.68f, -0.05f)
                lineTo(26f, 16.78f)
                verticalLineToRelative(5.47f)
                close()
                moveTo(19.25f, 2f)
                arcTo(3.75f, 3.75f, 0f, false, true, 23f, 5.75f)
                verticalLineToRelative(6.3f)
                curveToRelative(-0.24f, -0.03f, -0.5f, -0.05f, -0.75f, -0.05f)
                horizontalLineToRelative(-8.5f)
                arcTo(4.75f, 4.75f, 0f, false, false, 9f, 16.75f)
                verticalLineToRelative(5.5f)
                curveToRelative(0f, 0.26f, 0.02f, 0.5f, 0.06f, 0.75f)
                horizontalLineTo(5.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 2f, 19.25f)
                verticalLineTo(5.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 5.75f, 2f)
                horizontalLineToRelative(13.5f)
                close()
                moveToRelative(3f, 11f)
                curveToRelative(1.53f, 0f, 2.84f, 0.91f, 3.42f, 2.22f)
                lineTo(18f, 19.87f)
                lineToRelative(-7.67f, -4.65f)
                arcTo(3.75f, 3.75f, 0f, false, true, 13.75f, 13f)
                horizontalLineToRelative(8.5f)
                close()
                moveToRelative(-11.5f, -4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-7.5f)
                close()
                moveToRelative(-4f, -3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(11.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(6.75f)
                close()
            }
        }.build()
        return _MailTemplate28!!
    }

@Suppress("ObjectPropertyName")
private var _MailTemplate28: ImageVector? = null
