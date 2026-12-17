package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailAttach16: ImageVector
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
                moveTo(6.94f, 7.06f)
                curveToRelative(0.2f, 0.2f, 0.44f, 0.33f, 0.69f, 0.4f)
                curveToRelative(-0.11f, 0.24f, -0.19f, 0.5f, -0.22f, 0.75f)
                lineTo(7f, 8.43f)
                lineTo(1f, 5.2f)
                verticalLineTo(5f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(5.88f)
                lineTo(6.94f, 4.94f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 2.12f)
                close()
                moveTo(7.5f, 9.3f)
                arcToRelative(2.56f, 2.56f, 0f, false, false, 4.26f, 1.06f)
                lineTo(13f, 9.12f)
                verticalLineTo(11f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(3f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(6.34f)
                lineToRelative(5.76f, 3.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.48f, 0f)
                lineToRelative(0.26f, -0.14f)
                close()
                moveToRelative(3.73f, -5.82f)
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
