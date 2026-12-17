package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MailDismiss28: ImageVector
    get() {
        if (_MailDismiss28 != null) {
            return _MailDismiss28!!
        }
        _MailDismiss28 = ImageVector.Builder(
            name = "MailDismiss28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(27f, 7.5f)
                arcToRelative(6.5f, 6.5f, 0f, true, true, -13f, 0f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, 13f, 0f)
                close()
                moveToRelative(-9.15f, -3.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(2.64f, 2.65f)
                lineToRelative(-2.64f, 2.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(2.65f, -2.64f)
                lineToRelative(2.65f, 2.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineTo(21.21f, 7.5f)
                lineToRelative(2.64f, -2.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineTo(20.5f, 6.79f)
                lineToRelative(-2.65f, -2.64f)
                close()
                moveToRelative(5.65f, 15.6f)
                verticalLineToRelative(-5.37f)
                arcToRelative(7.49f, 7.49f, 0f, false, false, 1.5f, -0.88f)
                verticalLineToRelative(6.25f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3.07f, 3.24f)
                lineToRelative(-0.18f, 0.01f)
                horizontalLineTo(6.25f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3.24f, -3.07f)
                lineTo(3f, 19.75f)
                verticalLineTo(8.25f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 3.07f, -3.24f)
                lineTo(6.25f, 5f)
                horizontalLineToRelative(7.18f)
                curveToRelative(-0.17f, 0.48f, -0.3f, 0.98f, -0.36f, 1.5f)
                horizontalLineTo(6.25f)
                curveToRelative(-0.92f, 0f, -1.67f, 0.7f, -1.74f, 1.6f)
                lineToRelative(-0.01f, 0.15f)
                verticalLineToRelative(0.96f)
                lineToRelative(9.5f, 4.94f)
                lineToRelative(1.7f, -0.88f)
                curveToRelative(0.45f, 0.36f, 0.93f, 0.68f, 1.45f, 0.94f)
                lineToRelative(-2.8f, 1.46f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.58f, 0.04f)
                lineToRelative(-0.12f, -0.04f)
                lineTo(4.5f, 10.9f)
                verticalLineToRelative(8.85f)
                curveToRelative(0f, 0.92f, 0.7f, 1.67f, 1.6f, 1.74f)
                lineToRelative(0.15f, 0.01f)
                horizontalLineToRelative(15.5f)
                curveToRelative(0.92f, 0f, 1.67f, -0.7f, 1.74f, -1.6f)
                lineToRelative(0.01f, -0.15f)
                close()
            }
        }.build()
        return _MailDismiss28!!
    }

@Suppress("ObjectPropertyName")
private var _MailDismiss28: ImageVector? = null
