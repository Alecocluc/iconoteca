package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MailCopy32: ImageVector
    get() {
        if (_MailCopy32 != null) {
            return _MailCopy32!!
        }
        _MailCopy32 = ImageVector.Builder(
            name = "MailCopy32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 9.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 10.5f, 5f)
                horizontalLineToRelative(15f)
                arcTo(4.5f, 4.5f, 0f, false, true, 30f, 9.5f)
                verticalLineToRelative(10f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-15f)
                arcTo(4.5f, 4.5f, 0f, false, true, 6f, 19.5f)
                verticalLineToRelative(-10f)
                close()
                moveToRelative(2f, -0.05f)
                lineToRelative(10f, 5.41f)
                lineToRelative(10f, -5.41f)
                arcTo(2.5f, 2.5f, 0f, false, false, 25.5f, 7f)
                horizontalLineToRelative(-15f)
                arcTo(2.5f, 2.5f, 0f, false, false, 8f, 9.45f)
                close()
                moveToRelative(20f, 2.27f)
                lineToRelative(-9.52f, 5.16f)
                arcToRelative(1f, 1f, 0f, false, true, -0.96f, 0f)
                lineTo(8f, 11.72f)
                verticalLineToRelative(7.78f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, 2.5f)
                horizontalLineToRelative(15f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-7.78f)
                close()
                moveTo(2f, 13.5f)
                curveToRelative(0f, -1.56f, 0.8f, -2.93f, 2f, -3.74f)
                verticalLineToRelative(9.74f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, 6.5f, 6.5f)
                horizontalLineToRelative(14.74f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -3.74f, 2f)
                horizontalLineToRelative(-11f)
                arcTo(8.5f, 8.5f, 0f, false, true, 2f, 19.5f)
                verticalLineToRelative(-6f)
                close()
            }
        }.build()
        return _MailCopy32!!
    }

@Suppress("ObjectPropertyName")
private var _MailCopy32: ImageVector? = null
