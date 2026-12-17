package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailWarning16: ImageVector
    get() {
        if (_MailWarning16 != null) {
            return _MailWarning16!!
        }
        _MailWarning16 = ImageVector.Builder(
            name = "MailWarning16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.08f, 10.53f)
                arcTo(2f, 2f, 0f, false, false, 7f, 12f)
                horizontalLineTo(13f)
                verticalLineToRelative(1f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(3f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(8.34f)
                lineToRelative(4.08f, 2.2f)
                close()
                moveTo(7.27f, 5f)
                lineTo(5.22f, 9.1f)
                curveToRelative(-0.05f, 0.1f, -0.1f, 0.2f, -0.12f, 0.3f)
                lineTo(1f, 7.2f)
                verticalLineTo(7f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(4.27f)
                close()
                moveTo(6.1f, 9.55f)
                lineToRelative(3.5f, -7f)
                arcToRelative(1f, 1f, 0f, false, true, 1.78f, 0f)
                lineToRelative(3.5f, 7f)
                arcTo(1f, 1f, 0f, false, true, 14f, 11f)
                horizontalLineTo(7f)
                arcToRelative(1f, 1f, 0f, false, true, -0.9f, -1.45f)
                close()
                moveTo(10.5f, 4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
                moveToRelative(0.5f, 5.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -1f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                close()
            }
        }.build()
        return _MailWarning16!!
    }

@Suppress("ObjectPropertyName")
private var _MailWarning16: ImageVector? = null
