package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailMultiple16: ImageVector
    get() {
        if (_MailMultiple16 != null) {
            return _MailMultiple16!!
        }
        _MailMultiple16 = ImageVector.Builder(
            name = "MailMultiple16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1f, 4f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(0.2f)
                lineTo(7f, 7.43f)
                lineTo(1f, 4.2f)
                verticalLineTo(4f)
                close()
                moveToRelative(6.24f, 4.44f)
                lineTo(13f, 5.34f)
                verticalLineTo(10f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(3f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(5.34f)
                lineToRelative(5.76f, 3.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.48f, 0f)
                close()
                moveTo(5f, 14f)
                arcToRelative(2f, 2f, 0f, false, true, -1.73f, -1f)
                horizontalLineTo(11f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineTo(4.27f)
                curveToRelative(0.6f, 0.34f, 1f, 0.99f, 1f, 1.73f)
                verticalLineToRelative(4f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(5f)
                close()
            }
        }.build()
        return _MailMultiple16!!
    }

@Suppress("ObjectPropertyName")
private var _MailMultiple16: ImageVector? = null
