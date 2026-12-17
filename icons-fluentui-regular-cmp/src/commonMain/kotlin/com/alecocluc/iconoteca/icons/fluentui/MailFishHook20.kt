package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MailFishHook20: ImageVector
    get() {
        if (_MailFishHook20 != null) {
            return _MailFishHook20!!
        }
        _MailFishHook20 = ImageVector.Builder(
            name = "MailFishHook20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.5f, 3f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                close()
                moveToRelative(0.5f, 2.94f)
                arcToRelative(2f, 2f, 0f, true, false, -1f, 0f)
                verticalLineTo(8f)
                arcToRelative(3f, 3f, 0f, true, false, 6f, 0f)
                verticalLineTo(5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.85f, -0.35f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.35f, 0.85f)
                horizontalLineTo(18f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                verticalLineTo(5.94f)
                close()
                moveTo(10.5f, 4f)
                arcToRelative(3f, 3f, 0f, false, false, 0.17f, 1f)
                horizontalLineTo(4.5f)
                curveTo(3.67f, 5f, 3f, 5.67f, 3f, 6.5f)
                verticalLineToRelative(0.3f)
                lineToRelative(7f, 4.12f)
                lineToRelative(2.31f, -1.36f)
                curveToRelative(0.14f, 0.3f, 0.3f, 0.6f, 0.5f, 0.86f)
                lineToRelative(-2.56f, 1.51f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.42f, 0.04f)
                lineToRelative(-0.08f, -0.04f)
                lineTo(3f, 7.96f)
                verticalLineToRelative(6.54f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(11f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-2.63f)
                curveToRelative(0.35f, -0.09f, 0.7f, -0.23f, 1f, -0.4f)
                verticalLineToRelative(3.03f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-11f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 14.5f)
                verticalLineToRelative(-8f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 4f)
                horizontalLineToRelative(6f)
                close()
            }
        }.build()
        return _MailFishHook20!!
    }

@Suppress("ObjectPropertyName")
private var _MailFishHook20: ImageVector? = null
