package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailClock24: ImageVector
    get() {
        if (_MailClock24 != null) {
            return _MailClock24!!
        }
        _MailClock24 = ImageVector.Builder(
            name = "MailClock24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23f, 6.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 11f, 0f)
                close()
                moveTo(17.5f, 3f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(6f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveToRelative(4.5f, 8.19f)
                arcToRelative(6.48f, 6.48f, 0f, false, true, -7.24f, 1.2f)
                lineToRelative(-2.41f, 1.27f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.7f, 0f)
                lineTo(2f, 8.61f)
                verticalLineToRelative(8.32f)
                arcTo(3.25f, 3.25f, 0f, false, false, 5.26f, 20f)
                horizontalLineToRelative(13.68f)
                arcTo(3.25f, 3.25f, 0f, false, false, 22f, 16.74f)
                verticalLineToRelative(-5.56f)
                close()
                moveTo(11.5f, 4f)
                horizontalLineTo(5.06f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, -3.04f, 2.92f)
                lineTo(12f, 12.15f)
                lineToRelative(1.3f, -0.68f)
                arcTo(6.49f, 6.49f, 0f, false, true, 11.5f, 4f)
                close()
            }
        }.build()
        return _MailClock24!!
    }

@Suppress("ObjectPropertyName")
private var _MailClock24: ImageVector? = null
