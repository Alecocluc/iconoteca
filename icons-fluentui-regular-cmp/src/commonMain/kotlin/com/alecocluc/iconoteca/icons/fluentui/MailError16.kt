package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MailError16: ImageVector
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
                moveTo(12f, 13f)
                verticalLineToRelative(-2.2f)
                curveToRelative(0.35f, -0.1f, 0.68f, -0.24f, 1f, -0.4f)
                verticalLineTo(13f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(3f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(7f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(2.02f)
                arcToRelative(5.57f, 5.57f, 0f, false, false, 0f, 1f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(0.74f)
                lineToRelative(5f, 2.7f)
                lineToRelative(0.54f, -0.3f)
                curveToRelative(0.35f, 0.22f, 0.72f, 0.4f, 1.1f, 0.54f)
                lineToRelative(-1.4f, 0.76f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.48f, 0f)
                lineTo(2f, 8.88f)
                verticalLineTo(13f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(8f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                close()
                moveToRelative(-1.5f, -3f)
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
