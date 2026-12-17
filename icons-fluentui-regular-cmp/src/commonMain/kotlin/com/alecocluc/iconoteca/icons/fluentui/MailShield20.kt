package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MailShield20: ImageVector
    get() {
        if (_MailShield20 != null) {
            return _MailShield20!!
        }
        _MailShield20 = ImageVector.Builder(
            name = "MailShield20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 2.62f)
                arcToRelative(4.06f, 4.06f, 0f, false, true, -1f, -0.27f)
                arcToRelative(5.16f, 5.16f, 0f, false, true, -1.72f, -1.23f)
                arcToRelative(0.39f, 0.39f, 0f, false, false, -0.56f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -3.32f, 1.55f)
                arcToRelative(0.4f, 0.4f, 0f, false, false, -0.4f, 0.41f)
                verticalLineToRelative(2.77f)
                arcTo(5.5f, 5.5f, 0f, false, false, 12.01f, 9f)
                curveToRelative(0.27f, 0.37f, 0.6f, 0.7f, 0.99f, 1f)
                curveToRelative(0.52f, 0.4f, 1.15f, 0.73f, 1.87f, 0.98f)
                curveToRelative(0.09f, 0.03f, 0.17f, 0.03f, 0.26f, 0f)
                curveToRelative(2.56f, -0.89f, 3.87f, -2.71f, 3.87f, -5.4f)
                verticalLineTo(3f)
                arcToRelative(0.4f, 0.4f, 0f, false, false, -0.4f, -0.33f)
                curveToRelative(-0.2f, 0f, -0.4f, -0.02f, -0.6f, -0.05f)
                close()
                moveTo(10f, 4f)
                horizontalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 6.5f)
                verticalLineToRelative(8f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 17f)
                horizontalLineToRelative(11f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-4.03f)
                curveToRelative(-0.3f, 0.27f, -0.64f, 0.52f, -1f, 0.74f)
                verticalLineToRelative(3.29f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-11f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 14.5f)
                verticalLineTo(7.96f)
                lineToRelative(6.75f, 3.97f)
                lineToRelative(0.08f, 0.04f)
                curveToRelative(0.14f, 0.05f, 0.3f, 0.04f, 0.42f, -0.04f)
                lineToRelative(2.05f, -1.2f)
                arcToRelative(6.05f, 6.05f, 0f, false, true, -0.76f, -0.72f)
                lineToRelative(-1.54f, 0.91f)
                lineTo(3f, 6.8f)
                verticalLineToRelative(-0.3f)
                curveTo(3f, 5.67f, 3.67f, 5f, 4.5f, 5f)
                horizontalLineTo(10f)
                verticalLineTo(4f)
                close()
            }
        }.build()
        return _MailShield20!!
    }

@Suppress("ObjectPropertyName")
private var _MailShield20: ImageVector? = null
