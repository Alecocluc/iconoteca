package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MailAttach16: ImageVector
    get() {
        if (_MailAttach16 != null) {
            return _MailAttach16!!
        }
        _MailAttach16 = ImageVector.Builder(
            name = "MailAttach16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(7.4f, 8.21f)
                lineToRelative(-0.4f, 0.22f)
                lineToRelative(-5f, -2.69f)
                verticalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(4.88f)
                lineToRelative(1f, -1f)
                horizontalLineTo(3f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(9.12f)
                lineToRelative(-1f, 1f)
                verticalLineTo(11f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(6.88f)
                lineToRelative(4.76f, 2.56f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.48f, 0f)
                lineToRelative(0.26f, -0.14f)
                curveToRelative(-0.11f, -0.35f, -0.14f, -0.72f, -0.1f, -1.09f)
                close()
                moveToRelative(3.83f, -4.73f)
                lineTo(8.35f, 6.35f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, -0.7f)
                lineToRelative(2.87f, -2.88f)
                arcToRelative(2.63f, 2.63f, 0f, false, true, 3.71f, 3.71f)
                lineToRelative(-3.18f, 3.17f)
                arcToRelative(1.56f, 1.56f, 0f, false, true, -2.2f, -2.2f)
                lineToRelative(2.8f, -2.8f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, 0.7f)
                lineToRelative(-2.8f, 2.8f)
                arcToRelative(0.56f, 0.56f, 0f, false, false, 0.8f, 0.8f)
                lineToRelative(3.17f, -3.18f)
                arcToRelative(1.63f, 1.63f, 0f, false, false, -2.3f, -2.3f)
                close()
            }
        }.build()
        return _MailAttach16!!
    }

@Suppress("ObjectPropertyName")
private var _MailAttach16: ImageVector? = null
