package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MailShield16: ImageVector
    get() {
        if (_MailShield16 != null) {
            return _MailShield16!!
        }
        _MailShield16 = ImageVector.Builder(
            name = "MailShield16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 5f)
                horizontalLineTo(3f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineToRelative(-2.54f)
                arcToRelative(7.4f, 7.4f, 0f, false, true, -1f, 0.44f)
                verticalLineTo(13f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(8.88f)
                lineToRelative(4.76f, 2.56f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.48f, 0f)
                lineToRelative(2.32f, -1.25f)
                arcToRelative(5.88f, 5.88f, 0f, false, true, -0.86f, -0.68f)
                lineToRelative(-1.7f, 0.92f)
                lineToRelative(-5f, -2.69f)
                verticalLineTo(7f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(4.05f)
                lineTo(7f, 5.4f)
                verticalLineTo(5f)
                close()
                moveToRelative(7f, -2.56f)
                arcToRelative(3.52f, 3.52f, 0f, false, true, -1f, -0.35f)
                arcToRelative(4.72f, 4.72f, 0f, false, true, -1.25f, -0.98f)
                arcToRelative(0.33f, 0.33f, 0f, false, false, -0.5f, 0f)
                arcToRelative(3.89f, 3.89f, 0f, false, true, -2.9f, 1.39f)
                curveToRelative(-0.2f, 0f, -0.35f, 0.17f, -0.35f, 0.38f)
                verticalLineToRelative(2.48f)
                curveToRelative(0.04f, 1.03f, 0.29f, 1.91f, 0.75f, 2.64f)
                curveToRelative(0.24f, 0.37f, 0.53f, 0.7f, 0.88f, 1f)
                curveToRelative(0.48f, 0.4f, 1.07f, 0.73f, 1.76f, 0.98f)
                curveToRelative(0.07f, 0.03f, 0.15f, 0.03f, 0.22f, 0f)
                arcTo(4.75f, 4.75f, 0f, false, false, 15f, 5.13f)
                verticalLineTo(2.8f)
                arcToRelative(0.36f, 0.36f, 0f, false, false, -0.35f, -0.3f)
                curveToRelative(-0.22f, 0f, -0.44f, -0.02f, -0.65f, -0.06f)
                close()
            }
        }.build()
        return _MailShield16!!
    }

@Suppress("ObjectPropertyName")
private var _MailShield16: ImageVector? = null
