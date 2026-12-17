package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailFishHook32: ImageVector
    get() {
        if (_MailFishHook32 != null) {
            return _MailFishHook32!!
        }
        _MailFishHook32 = ImageVector.Builder(
            name = "MailFishHook32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 4.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                close()
                moveTo(24.5f, 6f)
                arcTo(3.5f, 3.5f, 0f, false, true, 22f, 9.36f)
                verticalLineToRelative(3.14f)
                arcToRelative(3f, 3f, 0f, false, false, 5.96f, 0.5f)
                horizontalLineTo(26f)
                arcToRelative(1f, 1f, 0f, false, true, -0.7f, -1.7f)
                lineToRelative(3f, -3f)
                arcTo(1f, 1f, 0f, false, true, 30f, 9f)
                verticalLineToRelative(3.5f)
                arcToRelative(5f, 5f, 0f, false, true, -10f, 0f)
                verticalLineTo(9.36f)
                arcTo(3.5f, 3.5f, 0f, true, true, 24.5f, 6f)
                close()
                moveToRelative(0.5f, 13f)
                curveToRelative(-1.9f, 0f, -3.62f, -0.82f, -4.8f, -2.12f)
                lineToRelative(-3.73f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, -0.94f, 0f)
                lineToRelative(-13.02f, -7f)
                lineToRelative(-0.51f, -0.3f)
                verticalLineTo(22.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 6.5f, 27f)
                horizontalLineToRelative(19f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.5f)
                verticalLineToRelative(-5.85f)
                arcTo(6.49f, 6.49f, 0f, false, true, 25f, 19f)
                close()
                moveTo(16f, 6f)
                curveToRelative(0f, -0.34f, 0.03f, -0.68f, 0.1f, -1f)
                horizontalLineTo(6.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 2f, 9.3f)
                lineToRelative(1.48f, 0.82f)
                lineTo(16f, 16.86f)
                lineToRelative(3.09f, -1.66f)
                arcToRelative(6.48f, 6.48f, 0f, false, true, -0.59f, -2.7f)
                verticalLineToRelative(-2.17f)
                arcTo(5f, 5f, 0f, false, true, 16f, 6f)
                close()
            }
        }.build()
        return _MailFishHook32!!
    }

@Suppress("ObjectPropertyName")
private var _MailFishHook32: ImageVector? = null
