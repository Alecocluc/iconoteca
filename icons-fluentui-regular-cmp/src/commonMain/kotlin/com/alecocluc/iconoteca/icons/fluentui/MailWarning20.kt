package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MailWarning20: ImageVector
    get() {
        if (_MailWarning20 != null) {
            return _MailWarning20!!
        }
        _MailWarning20 = ImageVector.Builder(
            name = "MailWarning20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(13.6f, 1.55f)
                lineToRelative(-3.5f, 7f)
                arcTo(1f, 1f, 0f, false, false, 11f, 10f)
                horizontalLineToRelative(7f)
                arcToRelative(1f, 1f, 0f, false, false, 0.9f, -1.45f)
                lineToRelative(-3.5f, -7f)
                arcToRelative(1f, 1f, 0f, false, false, -1.8f, 0f)
                close()
                moveTo(15f, 3.5f)
                verticalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                verticalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 1f, 0f)
                close()
                moveTo(14.5f, 9f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                close()
                moveToRelative(-10f, -5f)
                horizontalLineToRelative(6.77f)
                lineToRelative(-0.5f, 1f)
                horizontalLineTo(4.5f)
                curveTo(3.67f, 5f, 3f, 5.67f, 3f, 6.5f)
                verticalLineToRelative(0.3f)
                lineToRelative(7f, 4.12f)
                lineToRelative(0.17f, -0.1f)
                arcToRelative(2f, 2f, 0f, false, false, 0.84f, 0.18f)
                horizontalLineToRelative(0.83f)
                lineToRelative(-1.59f, 0.93f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.42f, 0.04f)
                lineToRelative(-0.08f, -0.04f)
                lineTo(3f, 7.96f)
                verticalLineToRelative(6.54f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(11f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(11f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(3.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-11f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 14.5f)
                verticalLineToRelative(-8f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 4f)
                close()
            }
        }.build()
        return _MailWarning20!!
    }

@Suppress("ObjectPropertyName")
private var _MailWarning20: ImageVector? = null
