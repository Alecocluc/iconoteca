package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailArrowDown16: ImageVector
    get() {
        if (_MailArrowDown16 != null) {
            return _MailArrowDown16!!
        }
        _MailArrowDown16 = ImageVector.Builder(
            name = "MailArrowDown16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 10.4f)
                arcToRelative(5.48f, 5.48f, 0f, false, true, -4.35f, 0.28f)
                lineToRelative(-1.41f, 0.76f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.48f, 0f)
                lineTo(1f, 8.34f)
                verticalLineTo(13f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineToRelative(-2.6f)
                close()
                moveTo(5.02f, 5f)
                horizontalLineTo(3f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(0.2f)
                lineToRelative(6f, 3.23f)
                lineToRelative(0.54f, -0.3f)
                arcTo(5.5f, 5.5f, 0f, false, true, 5.02f, 5f)
                close()
                moveToRelative(5.48f, 5f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 0f, -9f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 0f, 9f)
                close()
                moveTo(8.15f, 5.85f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineTo(10f, 6.29f)
                verticalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(2.8f)
                lineToRelative(1.15f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.7f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.35f, 0.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.35f, -0.14f)
                lineToRelative(-2f, -2f)
                close()
            }
        }.build()
        return _MailArrowDown16!!
    }

@Suppress("ObjectPropertyName")
private var _MailArrowDown16: ImageVector? = null
