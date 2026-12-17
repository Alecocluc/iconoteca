package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailFishHook28: ImageVector
    get() {
        if (_MailFishHook28 != null) {
            return _MailFishHook28!!
        }
        _MailFishHook28 = ImageVector.Builder(
            name = "MailFishHook28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.25f, 3.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                close()
                moveToRelative(3f, 1.5f)
                arcTo(3f, 3f, 0f, false, true, 20f, 7.9f)
                verticalLineToRelative(2.85f)
                arcToRelative(2.75f, 2.75f, 0f, true, false, 5.5f, 0f)
                verticalLineToRelative(-0.25f)
                horizontalLineToRelative(-1.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.53f, -1.28f)
                lineToRelative(2.5f, -2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.28f, 0.53f)
                verticalLineToRelative(3.5f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, -8.5f, 0f)
                verticalLineTo(7.91f)
                arcTo(3f, 3f, 0f, true, true, 22.25f, 5f)
                close()
                moveToRelative(-6.87f, -1f)
                arcToRelative(4.01f, 4.01f, 0f, false, false, 2.12f, 4.6f)
                verticalLineToRelative(2.15f)
                curveToRelative(0f, 0.44f, 0.05f, 0.87f, 0.16f, 1.28f)
                lineTo(14f, 13.91f)
                lineTo(2f, 7.76f)
                verticalLineToRelative(-0.01f)
                arcTo(3.75f, 3.75f, 0f, false, true, 5.75f, 4f)
                horizontalLineToRelative(9.63f)
                close()
                moveToRelative(2.85f, 9.43f)
                lineToRelative(-3.89f, 1.99f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.68f, 0f)
                lineTo(2f, 9.45f)
                verticalLineToRelative(9.8f)
                arcTo(3.75f, 3.75f, 0f, false, false, 5.75f, 23f)
                horizontalLineToRelative(16.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 26f, 19.25f)
                verticalLineToRelative(-4.38f)
                arcToRelative(5.23f, 5.23f, 0f, false, true, -7.77f, -1.44f)
                close()
            }
        }.build()
        return _MailFishHook28!!
    }

@Suppress("ObjectPropertyName")
private var _MailFishHook28: ImageVector? = null
