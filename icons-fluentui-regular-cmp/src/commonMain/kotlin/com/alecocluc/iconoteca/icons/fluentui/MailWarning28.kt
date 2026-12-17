package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MailWarning28: ImageVector
    get() {
        if (_MailWarning28 != null) {
            return _MailWarning28!!
        }
        _MailWarning28 = ImageVector.Builder(
            name = "MailWarning28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.7f, 5.5f)
                horizontalLineTo(5.76f)
                curveToRelative(-1.24f, 0f, -2.25f, 1f, -2.25f, 2.25f)
                verticalLineToRelative(0.78f)
                lineToRelative(10.4f, 5.33f)
                curveToRelative(0.33f, 0.5f, 0.83f, 0.89f, 1.43f, 1.05f)
                lineToRelative(-0.99f, 0.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.68f, 0f)
                lineTo(3.5f, 10.22f)
                verticalLineToRelative(9.04f)
                curveToRelative(0f, 1.24f, 1.01f, 2.25f, 2.25f, 2.25f)
                horizontalLineToRelative(16.5f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineTo(15f)
                horizontalLineTo(26f)
                verticalLineToRelative(4.25f)
                arcTo(3.75f, 3.75f, 0f, false, true, 22.25f, 23f)
                horizontalLineTo(5.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 2f, 19.25f)
                verticalLineTo(7.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 5.75f, 4f)
                horizontalLineToRelative(11.71f)
                lineToRelative(-0.75f, 1.5f)
                close()
                moveToRelative(2.96f, -3.67f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.68f, 0f)
                lineToRelative(5f, 9.99f)
                curveToRelative(0.5f, 1f, -0.22f, 2.18f, -1.34f, 2.18f)
                horizontalLineTo(16f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.34f, -2.18f)
                lineToRelative(5f, -10f)
                close()
                moveTo(21f, 11f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                close()
                moveToRelative(0f, -7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-5f)
                arcTo(0.5f, 0.5f, 0f, false, false, 21f, 4f)
                close()
            }
        }.build()
        return _MailWarning28!!
    }

@Suppress("ObjectPropertyName")
private var _MailWarning28: ImageVector? = null
