package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MailFishHook24: ImageVector
    get() {
        if (_MailFishHook24 != null) {
            return _MailFishHook24!!
        }
        _MailFishHook24 = ImageVector.Builder(
            name = "MailFishHook24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.25f, 3.5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                close()
                moveToRelative(2.5f, 1f)
                arcTo(2.5f, 2.5f, 0f, false, true, 17f, 6.89f)
                verticalLineToRelative(2.36f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 4.5f, 0f)
                verticalLineTo(9f)
                horizontalLineToRelative(-1.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.53f, -1.28f)
                lineToRelative(2f, -2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.28f, 0.53f)
                verticalLineToRelative(3f)
                arcToRelative(3.75f, 3.75f, 0f, true, true, -7.5f, 0f)
                verticalLineTo(6.89f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 3.25f, -2.39f)
                close()
                moveTo(12.79f, 4f)
                horizontalLineTo(5.07f)
                arcTo(3.25f, 3.25f, 0f, false, false, 2f, 7.26f)
                verticalLineToRelative(9.68f)
                arcTo(3.25f, 3.25f, 0f, false, false, 5.26f, 20f)
                horizontalLineToRelative(13.68f)
                arcTo(3.25f, 3.25f, 0f, false, false, 22f, 16.74f)
                verticalLineToRelative(-3.63f)
                curveToRelative(-0.45f, 0.32f, -0.95f, 0.57f, -1.5f, 0.71f)
                verticalLineToRelative(3.06f)
                curveToRelative(-0.08f, 0.9f, -0.83f, 1.61f, -1.75f, 1.61f)
                horizontalLineTo(5.11f)
                curveToRelative(-0.9f, -0.08f, -1.61f, -0.83f, -1.61f, -1.75f)
                verticalLineTo(9.37f)
                lineToRelative(8.15f, 4.3f)
                lineToRelative(0.1f, 0.04f)
                curveToRelative(0.2f, 0.07f, 0.41f, 0.05f, 0.6f, -0.05f)
                lineToRelative(3.06f, -1.6f)
                curveToRelative(-0.3f, -0.41f, -0.52f, -0.86f, -0.68f, -1.34f)
                lineTo(12f, 12.15f)
                lineTo(3.5f, 7.68f)
                verticalLineTo(7.1f)
                curveToRelative(0.08f, -0.9f, 0.83f, -1.61f, 1.75f, -1.61f)
                horizontalLineToRelative(7.64f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -0.1f, -1.5f)
                close()
            }
        }.build()
        return _MailFishHook24!!
    }

@Suppress("ObjectPropertyName")
private var _MailFishHook24: ImageVector? = null
