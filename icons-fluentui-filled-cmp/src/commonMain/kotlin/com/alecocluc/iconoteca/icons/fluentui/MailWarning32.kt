package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailWarning32: ImageVector
    get() {
        if (_MailWarning32 != null) {
            return _MailWarning32!!
        }
        _MailWarning32 = ImageVector.Builder(
            name = "MailWarning32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(2.51f, 11.87f)
                lineToRelative(13.02f, 7.01f)
                arcToRelative(1f, 1f, 0f, false, false, 0.94f, 0f)
                lineTo(23.68f, 15f)
                horizontalLineToRelative(5.82f)
                curveToRelative(0.17f, 0f, 0.34f, -0.02f, 0.5f, -0.05f)
                verticalLineToRelative(7.55f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-19f)
                arcTo(4.5f, 4.5f, 0f, false, true, 2f, 22.5f)
                verticalLineTo(11.59f)
                lineToRelative(0.51f, 0.28f)
                close()
                moveToRelative(14.76f, -0.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.2f, 3.63f)
                lineTo(16f, 16.86f)
                lineTo(3.48f, 10.12f)
                lineTo(2f, 9.3f)
                arcTo(4.5f, 4.5f, 0f, false, true, 6.5f, 5f)
                horizontalLineToRelative(13.96f)
                lineToRelative(-3.19f, 6.37f)
                close()
                moveToRelative(5.9f, -9.54f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.67f, 0f)
                lineToRelative(5f, 9.99f)
                curveToRelative(0.5f, 1f, -0.22f, 2.18f, -1.34f, 2.18f)
                horizontalLineToRelative(-10f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.34f, -2.18f)
                lineToRelative(5f, -10f)
                close()
                moveTo(24.5f, 11f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                close()
                moveToRelative(0f, -7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
            }
        }.build()
        return _MailWarning32!!
    }

@Suppress("ObjectPropertyName")
private var _MailWarning32: ImageVector? = null
