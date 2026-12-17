package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MailMultiple28: ImageVector
    get() {
        if (_MailMultiple28 != null) {
            return _MailMultiple28!!
        }
        _MailMultiple28 = ImageVector.Builder(
            name = "MailMultiple28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.25f, 5f)
                horizontalLineToRelative(13.5f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 3.24f, 3.07f)
                lineToRelative(0.01f, 0.18f)
                verticalLineToRelative(9.5f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3.07f, 3.24f)
                lineToRelative(-0.18f, 0.01f)
                horizontalLineTo(6.25f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3.24f, -3.07f)
                lineTo(3f, 17.75f)
                verticalLineToRelative(-9.5f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 3.07f, -3.24f)
                lineTo(6.25f, 5f)
                close()
                moveToRelative(15.25f, 5.37f)
                lineToRelative(-8.15f, 4.3f)
                curveToRelative(-0.19f, 0.1f, -0.4f, 0.1f, -0.6f, 0.04f)
                lineToRelative(-0.1f, -0.05f)
                lineToRelative(-8.15f, -4.29f)
                verticalLineToRelative(7.38f)
                curveToRelative(0f, 0.92f, 0.7f, 1.67f, 1.6f, 1.74f)
                lineToRelative(0.15f, 0.01f)
                horizontalLineToRelative(13.5f)
                curveToRelative(0.92f, 0f, 1.67f, -0.7f, 1.74f, -1.6f)
                lineToRelative(0.01f, -0.15f)
                verticalLineToRelative(-7.38f)
                close()
                moveTo(19.75f, 6.5f)
                horizontalLineTo(6.25f)
                curveToRelative(-0.92f, 0f, -1.67f, 0.7f, -1.74f, 1.6f)
                lineToRelative(-0.01f, 0.15f)
                verticalLineToRelative(0.43f)
                lineToRelative(8.5f, 4.47f)
                lineToRelative(8.5f, -4.47f)
                verticalLineToRelative(-0.43f)
                curveToRelative(0f, -0.92f, -0.7f, -1.67f, -1.6f, -1.74f)
                lineToRelative(-0.15f, -0.01f)
                close()
                moveTo(6.01f, 22f)
                curveToRelative(0.58f, 0.9f, 1.59f, 1.5f, 2.74f, 1.5f)
                horizontalLineToRelative(11.5f)
                curveToRelative(2.9f, 0f, 5.25f, -2.35f, 5.25f, -5.25f)
                verticalLineToRelative(-7.5f)
                curveToRelative(0f, -1.15f, -0.6f, -2.16f, -1.5f, -2.74f)
                verticalLineToRelative(10.24f)
                arcTo(3.75f, 3.75f, 0f, false, true, 20.25f, 22f)
                horizontalLineTo(6.01f)
                close()
            }
        }.build()
        return _MailMultiple28!!
    }

@Suppress("ObjectPropertyName")
private var _MailMultiple28: ImageVector? = null
