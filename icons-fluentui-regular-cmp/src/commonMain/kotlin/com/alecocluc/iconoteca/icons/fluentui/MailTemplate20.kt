package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MailTemplate20: ImageVector
    get() {
        if (_MailTemplate20 != null) {
            return _MailTemplate20!!
        }
        _MailTemplate20 = ImageVector.Builder(
            name = "MailTemplate20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 2f)
                horizontalLineToRelative(9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 16f, 4.5f)
                verticalLineToRelative(3.54f)
                arcToRelative(3.53f, 3.53f, 0f, false, false, -0.5f, -0.04f)
                horizontalLineTo(15f)
                verticalLineTo(4.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-9f)
                curveTo(3.67f, 3f, 3f, 3.67f, 3f, 4.5f)
                verticalLineToRelative(9f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(6f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 0.17f, 0.01f, 0.34f, 0.04f, 0.5f)
                horizontalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 13.5f)
                verticalLineToRelative(-9f)
                close()
                moveToRelative(11f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(5f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                close()
                moveToRelative(-8f, -2f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveToRelative(2f, 6f)
                arcTo(2.5f, 2.5f, 0f, false, true, 9.5f, 9f)
                horizontalLineToRelative(6f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.5f, 2.5f)
                verticalLineToRelative(4f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-6f)
                arcTo(2.5f, 2.5f, 0f, false, true, 7f, 15.5f)
                verticalLineToRelative(-4f)
                close()
                moveTo(9.5f, 10f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.48f, 1.23f)
                lineToRelative(4.48f, 2.69f)
                lineToRelative(4.48f, -2.69f)
                arcTo(1.5f, 1.5f, 0f, false, false, 15.5f, 10f)
                horizontalLineToRelative(-6f)
                close()
                moveTo(8f, 15.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(6f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-3.12f)
                lineToRelative(-4.24f, 2.55f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.52f, 0f)
                lineTo(8f, 12.38f)
                verticalLineToRelative(3.12f)
                close()
            }
        }.build()
        return _MailTemplate20!!
    }

@Suppress("ObjectPropertyName")
private var _MailTemplate20: ImageVector? = null
