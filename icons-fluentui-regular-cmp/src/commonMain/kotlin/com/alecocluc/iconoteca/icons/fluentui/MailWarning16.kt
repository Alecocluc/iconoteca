package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MailWarning16: ImageVector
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
                moveTo(7.27f, 5f)
                horizontalLineTo(3f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(8.88f)
                lineToRelative(3.08f, 1.65f)
                curveToRelative(-0.1f, -0.35f, -0.1f, -0.74f, 0.02f, -1.12f)
                lineTo(2f, 7.74f)
                verticalLineTo(7f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(3.77f)
                lineToRelative(0.5f, -1f)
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
