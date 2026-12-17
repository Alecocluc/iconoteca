package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MailRewind24: ImageVector
    get() {
        if (_MailRewind24 != null) {
            return _MailRewind24!!
        }
        _MailRewind24 = ImageVector.Builder(
            name = "MailRewind24",
            defaultWidth = 25.dp,
            defaultHeight = 24.dp,
            viewportWidth = 25f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 9f)
                verticalLineTo(6.83f)
                lineToRelative(3.34f, 2.92f)
                arcTo(1f, 1f, 0f, false, false, 24f, 9f)
                verticalLineTo(2f)
                arcToRelative(1f, 1f, 0f, false, false, -1.66f, -0.75f)
                lineTo(19f, 4.17f)
                verticalLineTo(2f)
                arcToRelative(1f, 1f, 0f, false, false, -1.66f, -0.75f)
                lineToRelative(-4f, 3.5f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 1.5f)
                lineToRelative(4f, 3.5f)
                arcTo(1f, 1f, 0f, false, false, 19f, 9f)
                close()
                moveToRelative(-7f, 3.15f)
                lineTo(16.1f, 10f)
                lineToRelative(0.59f, 0.52f)
                arcToRelative(2f, 2f, 0f, false, false, 0.82f, 0.43f)
                lineToRelative(-5.16f, 2.72f)
                curveToRelative(-0.19f, 0.1f, -0.4f, 0.12f, -0.6f, 0.05f)
                lineToRelative(-0.1f, -0.05f)
                lineTo(3.5f, 9.37f)
                verticalLineToRelative(7.38f)
                curveToRelative(0f, 0.92f, 0.7f, 1.67f, 1.6f, 1.74f)
                lineToRelative(0.15f, 0.01f)
                horizontalLineToRelative(13.5f)
                curveToRelative(0.92f, 0f, 1.67f, -0.7f, 1.74f, -1.6f)
                lineToRelative(0.01f, -0.15f)
                verticalLineTo(9.47f)
                lineToRelative(1.19f, 1.04f)
                curveToRelative(0.1f, 0.08f, 0.2f, 0.16f, 0.31f, 0.22f)
                verticalLineToRelative(6.02f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3.07f, 3.24f)
                lineToRelative(-0.18f, 0.01f)
                horizontalLineTo(5.25f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3.24f, -3.07f)
                lineTo(2f, 16.75f)
                verticalLineToRelative(-9.5f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 3.07f, -3.24f)
                lineTo(5.25f, 4f)
                horizontalLineToRelative(7.43f)
                arcTo(2f, 2f, 0f, false, false, 12f, 5.5f)
                horizontalLineTo(5.25f)
                curveToRelative(-0.92f, 0f, -1.67f, 0.7f, -1.74f, 1.6f)
                lineToRelative(-0.01f, 0.15f)
                verticalLineToRelative(0.43f)
                lineToRelative(8.5f, 4.47f)
                close()
            }
        }.build()
        return _MailRewind24!!
    }

@Suppress("ObjectPropertyName")
private var _MailRewind24: ImageVector? = null
