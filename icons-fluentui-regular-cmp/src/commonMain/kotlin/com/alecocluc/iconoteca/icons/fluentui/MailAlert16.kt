package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MailAlert16: ImageVector
    get() {
        if (_MailAlert16 != null) {
            return _MailAlert16!!
        }
        _MailAlert16 = ImageVector.Builder(
            name = "MailAlert16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.5f, 4f)
                arcToRelative(3f, 3f, 0f, false, true, 6f, 0f)
                verticalLineToRelative(2f)
                lineToRelative(1.32f, 1.12f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.33f, 0.88f)
                horizontalLineTo(6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.32f, -0.88f)
                lineTo(7.5f, 6f)
                verticalLineTo(4f)
                close()
                moveToRelative(3f, 6f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.42f, -1f)
                horizontalLineToRelative(2.83f)
                curveToRelative(-0.2f, 0.58f, -0.76f, 1f, -1.41f, 1f)
                close()
                moveTo(3f, 5f)
                horizontalLineToRelative(3.5f)
                verticalLineToRelative(0.54f)
                lineTo(5.95f, 6f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(0.74f)
                lineToRelative(5f, 2.7f)
                lineToRelative(1.32f, -0.72f)
                curveToRelative(0.17f, 0.3f, 0.4f, 0.57f, 0.67f, 0.77f)
                lineToRelative(-1.75f, 0.95f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.48f, 0f)
                lineTo(2f, 8.88f)
                verticalLineTo(13f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(8f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-2.5f)
                curveToRelative(0.39f, -0.3f, 0.7f, -0.7f, 0.86f, -1.17f)
                lineToRelative(0.12f, -0.33f)
                horizontalLineTo(13f)
                verticalLineToRelative(4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(3f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(7f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                close()
            }
        }.build()
        return _MailAlert16!!
    }

@Suppress("ObjectPropertyName")
private var _MailAlert16: ImageVector? = null
