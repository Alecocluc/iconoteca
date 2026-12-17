package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MailAlert28: ImageVector
    get() {
        if (_MailAlert28 != null) {
            return _MailAlert28!!
        }
        _MailAlert28 = ImageVector.Builder(
            name = "MailAlert28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.5f, 1f)
                arcTo(4.5f, 4.5f, 0f, false, false, 16f, 5.5f)
                verticalLineTo(8f)
                lineToRelative(-1.62f, 1.88f)
                curveToRelative(-0.22f, 0.25f, -0.33f, 0.37f, -0.36f, 0.47f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.28f, 0.6f)
                curveToRelative(0.1f, 0.05f, 0.26f, 0.05f, 0.6f, 0.05f)
                horizontalLineToRelative(11.2f)
                curveToRelative(0.33f, 0f, 0.5f, 0f, 0.6f, -0.04f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.27f, -0.6f)
                curveToRelative(-0.03f, -0.1f, -0.14f, -0.23f, -0.35f, -0.48f)
                lineTo(25f, 8f)
                verticalLineTo(5.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 20.5f, 1f)
                close()
                moveToRelative(0f, 13f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                horizontalLineToRelative(-4f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                close()
                moveToRelative(-6.5f, 0.15f)
                lineToRelative(3.52f, -1.83f)
                curveToRelative(0.06f, 0.53f, 0.25f, 1f, 0.54f, 1.42f)
                lineToRelative(-3.71f, 1.93f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.58f, 0.04f)
                lineToRelative(-0.12f, -0.04f)
                lineTo(4.5f, 10.9f)
                verticalLineToRelative(8.85f)
                curveToRelative(0f, 0.92f, 0.7f, 1.67f, 1.6f, 1.74f)
                lineToRelative(0.15f, 0.01f)
                horizontalLineToRelative(15.5f)
                curveToRelative(0.92f, 0f, 1.67f, -0.7f, 1.74f, -1.6f)
                lineToRelative(0.01f, -0.15f)
                verticalLineTo(12f)
                horizontalLineTo(25f)
                verticalLineToRelative(7.75f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3.07f, 3.24f)
                lineToRelative(-0.18f, 0.01f)
                horizontalLineTo(6.25f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3.24f, -3.07f)
                lineTo(3f, 19.75f)
                verticalLineTo(8.25f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 3.07f, -3.24f)
                lineTo(6.25f, 5f)
                horizontalLineToRelative(8.77f)
                lineToRelative(-0.02f, 0.5f)
                verticalLineToRelative(1f)
                horizontalLineTo(6.25f)
                curveToRelative(-0.92f, 0f, -1.67f, 0.7f, -1.74f, 1.6f)
                lineToRelative(-0.01f, 0.15f)
                verticalLineToRelative(0.96f)
                lineToRelative(9.5f, 4.94f)
                close()
            }
        }.build()
        return _MailAlert28!!
    }

@Suppress("ObjectPropertyName")
private var _MailAlert28: ImageVector? = null
