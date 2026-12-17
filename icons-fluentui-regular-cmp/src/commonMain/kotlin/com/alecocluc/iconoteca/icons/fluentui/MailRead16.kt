package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MailRead16: ImageVector
    get() {
        if (_MailRead16 != null) {
            return _MailRead16!!
        }
        _MailRead16 = ImageVector.Builder(
            name = "MailRead16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.24f, 1.56f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.48f, 0f)
                lineTo(1.8f, 4.78f)
                arcTo(1.5f, 1.5f, 0f, false, false, 1f, 6.1f)
                verticalLineTo(12f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(10f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(6.1f)
                curveToRelative(0f, -0.55f, -0.3f, -1.06f, -0.79f, -1.32f)
                lineTo(8.24f, 1.56f)
                close()
                moveToRelative(-5.98f, 4.1f)
                lineTo(8f, 2.56f)
                lineToRelative(5.74f, 3.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.15f, 0.13f)
                lineTo(8f, 8.93f)
                lineTo(2.1f, 5.8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.16f, -0.13f)
                close()
                moveTo(2f, 6.86f)
                lineToRelative(5.76f, 3.08f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.48f, 0f)
                lineTo(14f, 6.87f)
                verticalLineTo(12f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(6.87f)
                close()
            }
        }.build()
        return _MailRead16!!
    }

@Suppress("ObjectPropertyName")
private var _MailRead16: ImageVector? = null
