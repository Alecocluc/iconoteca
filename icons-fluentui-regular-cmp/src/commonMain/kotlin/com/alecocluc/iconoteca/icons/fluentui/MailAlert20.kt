package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MailAlert20: ImageVector
    get() {
        if (_MailAlert20 != null) {
            return _MailAlert20!!
        }
        _MailAlert20 = ImageVector.Builder(
            name = "MailAlert20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.5f, 4f)
                arcToRelative(3f, 3f, 0f, false, true, 6f, 0f)
                verticalLineToRelative(2f)
                lineToRelative(1.32f, 1.12f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.33f, 0.88f)
                horizontalLineTo(10.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.32f, -0.88f)
                lineTo(11.5f, 6f)
                verticalLineTo(4f)
                close()
                moveToRelative(3f, 6f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.42f, -1f)
                horizontalLineToRelative(2.83f)
                curveToRelative(-0.2f, 0.58f, -0.76f, 1f, -1.41f, 1f)
                close()
                moveToRelative(-10f, -5f)
                horizontalLineToRelative(6f)
                verticalLineTo(4f)
                horizontalLineToRelative(-6f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 6.5f)
                verticalLineToRelative(8f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 17f)
                horizontalLineToRelative(11f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineTo(9f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(5.5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-11f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 14.5f)
                verticalLineTo(7.96f)
                lineToRelative(6.75f, 3.97f)
                lineToRelative(0.08f, 0.04f)
                curveToRelative(0.14f, 0.05f, 0.3f, 0.04f, 0.42f, -0.04f)
                lineToRelative(2.62f, -1.54f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -0.62f, -0.8f)
                lineTo(10f, 10.93f)
                lineTo(3f, 6.8f)
                verticalLineToRelative(-0.3f)
                curveTo(3f, 5.67f, 3.67f, 5f, 4.5f, 5f)
                close()
            }
        }.build()
        return _MailAlert20!!
    }

@Suppress("ObjectPropertyName")
private var _MailAlert20: ImageVector? = null
