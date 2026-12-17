package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailList16: ImageVector
    get() {
        if (_MailList16 != null) {
            return _MailList16!!
        }
        _MailList16 = ImageVector.Builder(
            name = "MailList16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.91f, 8f)
                horizontalLineTo(14f)
                verticalLineToRelative(3f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(6.34f)
                lineToRelative(5.76f, 3.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.48f, 0f)
                lineTo(10.9f, 8f)
                close()
                moveTo(8.1f, 3f)
                curveToRelative(0.06f, 0.19f, 0.16f, 0.36f, 0.3f, 0.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 2f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0.59f, 2.4f)
                lineTo(8f, 8.44f)
                lineTo(2f, 5.2f)
                verticalLineTo(5f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(4.09f)
                close()
                moveTo(9.5f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-5f)
                close()
                moveToRelative(0f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-5f)
                close()
                moveToRelative(0f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-5f)
                close()
            }
        }.build()
        return _MailList16!!
    }

@Suppress("ObjectPropertyName")
private var _MailList16: ImageVector? = null
