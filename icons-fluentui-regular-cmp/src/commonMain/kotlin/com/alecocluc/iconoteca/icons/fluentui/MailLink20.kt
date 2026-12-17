package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MailLink20: ImageVector
    get() {
        if (_MailLink20 != null) {
            return _MailLink20!!
        }
        _MailLink20 = ImageVector.Builder(
            name = "MailLink20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.5f, 3f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, 5f)
                horizontalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                horizontalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-0.5f)
                close()
                moveTo(16f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(0.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 3f)
                horizontalLineTo(16f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(0.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -5f)
                horizontalLineTo(16f)
                close()
                moveToRelative(-4f, 2.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveToRelative(-2f, 5.42f)
                lineTo(13.26f, 9f)
                horizontalLineToRelative(1.97f)
                lineToRelative(-4.98f, 2.93f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.42f, 0.04f)
                lineToRelative(-0.08f, -0.04f)
                lineTo(3f, 7.96f)
                verticalLineToRelative(6.54f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(11f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(8.96f)
                curveToRelative(0.35f, -0.05f, 0.69f, -0.15f, 1f, -0.3f)
                verticalLineToRelative(5.84f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-11f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 14.5f)
                verticalLineToRelative(-8f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 4f)
                horizontalLineToRelative(4.84f)
                curveToRelative(-0.15f, 0.31f, -0.25f, 0.65f, -0.3f, 1f)
                horizontalLineTo(4.5f)
                curveTo(3.67f, 5f, 3f, 5.67f, 3f, 6.5f)
                verticalLineToRelative(0.3f)
                lineToRelative(7f, 4.12f)
                close()
            }
        }.build()
        return _MailLink20!!
    }

@Suppress("ObjectPropertyName")
private var _MailLink20: ImageVector? = null
