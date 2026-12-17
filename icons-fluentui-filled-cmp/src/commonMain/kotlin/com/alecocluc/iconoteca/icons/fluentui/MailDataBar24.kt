package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailDataBar24: ImageVector
    get() {
        if (_MailDataBar24 != null) {
            return _MailDataBar24!!
        }
        _MailDataBar24 = ImageVector.Builder(
            name = "MailDataBar24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 8.6f)
                verticalLineToRelative(3.45f)
                arcToRelative(2.51f, 2.51f, 0f, false, false, -2f, 0.45f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -1.27f, -2.18f)
                lineTo(22f, 8.61f)
                close()
                moveTo(5.25f, 20f)
                horizontalLineTo(11f)
                verticalLineToRelative(-3.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 4f, -2f)
                verticalLineToRelative(-2f)
                lineToRelative(0.01f, -0.23f)
                lineToRelative(-2.66f, 1.4f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.7f, 0f)
                lineTo(2f, 8.6f)
                verticalLineToRelative(8.32f)
                arcTo(3.25f, 3.25f, 0f, false, false, 5.26f, 20f)
                close()
                moveToRelative(0f, -16f)
                horizontalLineToRelative(13.5f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 3.23f, 2.92f)
                lineTo(12f, 12.15f)
                lineTo(2.02f, 6.92f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 3.04f, -2.91f)
                lineTo(5.25f, 4f)
                close()
                moveToRelative(12.25f, 7f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineToRelative(8f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 3f, 0f)
                verticalLineToRelative(-8f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                close()
                moveToRelative(4f, 2f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineToRelative(6f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 3f, 0f)
                verticalLineToRelative(-6f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                close()
                moveTo(12f, 16.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                verticalLineToRelative(4f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -3f, 0f)
                verticalLineToRelative(-4f)
                close()
            }
        }.build()
        return _MailDataBar24!!
    }

@Suppress("ObjectPropertyName")
private var _MailDataBar24: ImageVector? = null
