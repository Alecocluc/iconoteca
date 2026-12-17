package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailFishHook20: ImageVector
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
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                close()
                moveToRelative(2f, 1f)
                arcTo(2f, 2f, 0f, false, true, 14f, 5.94f)
                verticalLineTo(8f)
                arcToRelative(2f, 2f, 0f, true, false, 4f, 0f)
                horizontalLineToRelative(-1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.35f, -0.85f)
                lineToRelative(2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.85f, 0.35f)
                verticalLineTo(8f)
                arcToRelative(3f, 3f, 0f, true, true, -6f, 0f)
                verticalLineTo(5.94f)
                arcTo(2f, 2f, 0f, true, true, 15.5f, 4f)
                close()
                moveToRelative(-5f, 0f)
                horizontalLineToRelative(-6f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.48f, 2.22f)
                lineToRelative(7.98f, 4.7f)
                lineToRelative(2.31f, -1.36f)
                curveToRelative(-0.2f, -0.48f, -0.31f, -1f, -0.31f, -1.56f)
                verticalLineTo(6.6f)
                arcTo(3f, 3f, 0f, false, true, 10.5f, 4f)
                close()
                moveToRelative(2.32f, 6.42f)
                arcTo(4f, 4f, 0f, false, false, 18f, 11.46f)
                verticalLineToRelative(3.04f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-11f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 14.5f)
                verticalLineTo(7.37f)
                lineToRelative(7.75f, 4.56f)
                curveToRelative(0.15f, 0.1f, 0.35f, 0.1f, 0.5f, 0f)
                lineToRelative(2.57f, -1.5f)
                close()
            }
        }.build()
        return _MailFishHook20!!
    }

@Suppress("ObjectPropertyName")
private var _MailFishHook20: ImageVector? = null
