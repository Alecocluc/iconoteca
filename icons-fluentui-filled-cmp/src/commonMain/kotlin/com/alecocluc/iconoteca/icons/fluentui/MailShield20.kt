package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailShield20: ImageVector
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
                moveToRelative(-5.7f, 8.1f)
                lineToRelative(0.1f, 0.07f)
                curveToRelative(0.61f, 0.48f, 1.34f, 0.85f, 2.15f, 1.13f)
                curveToRelative(0.29f, 0.1f, 0.61f, 0.1f, 0.9f, 0f)
                arcTo(7.36f, 7.36f, 0f, false, false, 18f, 10.47f)
                verticalLineToRelative(4.03f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-11f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 14.5f)
                verticalLineTo(7.37f)
                lineToRelative(7.75f, 4.56f)
                curveToRelative(0.15f, 0.1f, 0.35f, 0.1f, 0.5f, 0f)
                lineToRelative(2.05f, -1.2f)
                close()
                moveTo(10f, 4f)
                verticalLineTo(5.88f)
                arcToRelative(6.49f, 6.49f, 0f, false, false, 1.54f, 4.13f)
                lineToRelative(-1.54f, 0.91f)
                lineToRelative(-7.98f, -4.7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 4f)
                horizontalLineTo(10f)
                close()
            }
        }.build()
        return _MailShield20!!
    }

@Suppress("ObjectPropertyName")
private var _MailShield20: ImageVector? = null
