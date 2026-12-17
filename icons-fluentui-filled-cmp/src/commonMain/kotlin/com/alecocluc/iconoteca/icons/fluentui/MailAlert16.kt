package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailAlert16: ImageVector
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
                lineToRelative(-0.97f, 0.82f)
                arcTo(1.5f, 1.5f, 0f, false, false, 6.5f, 9f)
                horizontalLineToRelative(1.52f)
                lineToRelative(0.12f, 0.33f)
                curveToRelative(0.05f, 0.14f, 0.1f, 0.26f, 0.18f, 0.39f)
                lineToRelative(-1.33f, 0.71f)
                lineTo(1f, 7.2f)
                verticalLineTo(7f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                close()
                moveToRelative(7.5f, 6f)
                curveToRelative(-0.57f, 0f, -1.1f, -0.19f, -1.51f, -0.51f)
                lineToRelative(-1.76f, 0.95f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.48f, 0f)
                lineTo(1f, 8.34f)
                verticalLineTo(13f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(7.98f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(9f)
                lineToRelative(-0.12f, 0.33f)
                arcTo(2.5f, 2.5f, 0f, false, true, 10.5f, 11f)
                close()
            }
        }.build()
        return _MailAlert16!!
    }

@Suppress("ObjectPropertyName")
private var _MailAlert16: ImageVector? = null
