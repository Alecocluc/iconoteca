package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MailFishHook28: ImageVector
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
                moveToRelative(-6.97f, 0.5f)
                horizontalLineTo(5.75f)
                curveToRelative(-1.24f, 0f, -2.25f, 1f, -2.25f, 2.25f)
                verticalLineToRelative(0.78f)
                lineTo(14f, 13.91f)
                lineToRelative(3.66f, -1.88f)
                curveToRelative(0.12f, 0.5f, 0.32f, 0.97f, 0.57f, 1.4f)
                lineToRelative(-3.89f, 1.99f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.68f, 0f)
                lineTo(3.5f, 10.22f)
                verticalLineToRelative(9.03f)
                curveToRelative(0f, 1.24f, 1.01f, 2.25f, 2.25f, 2.25f)
                horizontalLineToRelative(16.5f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineTo(15.7f)
                curveToRelative(0.55f, -0.2f, 1.05f, -0.47f, 1.5f, -0.83f)
                verticalLineToRelative(4.38f)
                arcTo(3.75f, 3.75f, 0f, false, true, 22.25f, 23f)
                horizontalLineTo(5.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 2f, 19.25f)
                verticalLineTo(7.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 5.75f, 4f)
                horizontalLineToRelative(9.63f)
                arcToRelative(4.01f, 4.01f, 0f, false, false, -0.1f, 1.5f)
                close()
            }
        }.build()
        return _MailFishHook28!!
    }

@Suppress("ObjectPropertyName")
private var _MailFishHook28: ImageVector? = null
