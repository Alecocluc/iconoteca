package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailError16: ImageVector
    get() {
        if (_MailError16 != null) {
            return _MailError16!!
        }
        _MailError16 = ImageVector.Builder(
            name = "MailError16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.5f, 11f)
                curveToRelative(0.9f, 0f, 1.75f, -0.22f, 2.5f, -0.6f)
                verticalLineTo(13f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(3f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(8.34f)
                lineToRelative(5.76f, 3.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.48f, 0f)
                lineToRelative(1.4f, -0.76f)
                curveToRelative(0.59f, 0.2f, 1.21f, 0.32f, 1.86f, 0.32f)
                close()
                moveTo(3f, 5f)
                horizontalLineToRelative(2.02f)
                lineTo(5f, 5.5f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 2.54f, 4.64f)
                lineToRelative(-0.54f, 0.3f)
                lineTo(1f, 7.2f)
                verticalLineTo(7f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                close()
                moveToRelative(7.5f, 5f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 0f, -9f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 0f, 9f)
                close()
                moveTo(10f, 3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-2f)
                close()
                moveToRelative(1.13f, 4f)
                arcToRelative(0.62f, 0.62f, 0f, true, true, -1.25f, 0f)
                arcToRelative(0.62f, 0.62f, 0f, false, true, 1.24f, 0f)
                close()
            }
        }.build()
        return _MailError16!!
    }

@Suppress("ObjectPropertyName")
private var _MailError16: ImageVector? = null
