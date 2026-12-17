package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MailList24: ImageVector
    get() {
        if (_MailList24 != null) {
            return _MailList24!!
        }
        _MailList24 = ImageVector.Builder(
            name = "MailList24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.53f, 4f)
                horizontalLineTo(5.07f)
                arcTo(3.25f, 3.25f, 0f, false, false, 2f, 7.26f)
                verticalLineToRelative(9.68f)
                arcTo(3.25f, 3.25f, 0f, false, false, 5.26f, 20f)
                horizontalLineToRelative(13.68f)
                arcTo(3.25f, 3.25f, 0f, false, false, 22f, 16.74f)
                verticalLineTo(9.33f)
                curveToRelative(-0.23f, 0.11f, -0.48f, 0.17f, -0.75f, 0.17f)
                horizontalLineToRelative(-0.75f)
                verticalLineToRelative(7.39f)
                curveToRelative(-0.08f, 0.9f, -0.83f, 1.61f, -1.75f, 1.61f)
                horizontalLineTo(5.11f)
                curveToRelative(-0.9f, -0.08f, -1.61f, -0.83f, -1.61f, -1.75f)
                verticalLineTo(9.37f)
                lineToRelative(8.15f, 4.3f)
                lineToRelative(0.1f, 0.04f)
                curveToRelative(0.2f, 0.07f, 0.41f, 0.05f, 0.6f, -0.05f)
                lineToRelative(7.9f, -4.16f)
                horizontalLineToRelative(-3.21f)
                lineTo(12f, 12.15f)
                lineTo(3.5f, 7.68f)
                verticalLineTo(7.1f)
                curveToRelative(0.08f, -0.9f, 0.83f, -1.61f, 1.75f, -1.61f)
                horizontalLineToRelative(6.77f)
                arcToRelative(1.76f, 1.76f, 0f, false, true, 0.5f, -1.5f)
                close()
                moveToRelative(8.72f, -2f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, 1.5f)
                horizontalLineToRelative(-7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.75f, -0.75f)
                horizontalLineToRelative(7.5f)
                close()
                moveToRelative(0f, 2.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, 1.5f)
                horizontalLineToRelative(-7.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, -1.5f)
                horizontalLineToRelative(7.5f)
                close()
                moveTo(13f, 7.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
            }
        }.build()
        return _MailList24!!
    }

@Suppress("ObjectPropertyName")
private var _MailList24: ImageVector? = null
