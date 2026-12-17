package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MailOff20: ImageVector
    get() {
        if (_MailOff20 != null) {
            return _MailOff20!!
        }
        _MailOff20 = ImageVector.Builder(
            name = "MailOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.85f, 2.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineTo(3.5f, 4.21f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 6.5f)
                verticalLineToRelative(8f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 17f)
                horizontalLineToRelative(11f)
                curveToRelative(0.24f, 0f, 0.47f, -0.03f, 0.7f, -0.1f)
                lineToRelative(0.95f, 0.95f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-15f, -15f)
                close()
                moveTo(15.3f, 16f)
                horizontalLineTo(4.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 14.5f)
                verticalLineTo(7.96f)
                lineToRelative(6.75f, 3.97f)
                lineToRelative(0.08f, 0.04f)
                curveToRelative(0.14f, 0.05f, 0.3f, 0.04f, 0.42f, -0.04f)
                lineToRelative(0.61f, -0.36f)
                lineTo(15.3f, 16f)
                close()
                moveToRelative(-5.16f, -5.16f)
                lineToRelative(-0.13f, 0.08f)
                lineTo(3f, 6.8f)
                verticalLineToRelative(-0.3f)
                curveToRelative(0f, -0.76f, 0.57f, -1.4f, 1.3f, -1.49f)
                lineToRelative(5.83f, 5.83f)
                close()
                moveTo(17f, 6.8f)
                lineToRelative(-5.09f, 3f)
                lineToRelative(0.73f, 0.72f)
                lineTo(17f, 7.96f)
                verticalLineToRelative(6.54f)
                curveToRelative(0f, 0.12f, -0.01f, 0.23f, -0.04f, 0.34f)
                lineToRelative(0.78f, 0.78f)
                curveToRelative(0.17f, -0.34f, 0.26f, -0.72f, 0.26f, -1.12f)
                verticalLineToRelative(-8f)
                arcTo(2.5f, 2.5f, 0f, false, false, 15.5f, 4f)
                horizontalLineTo(6.12f)
                lineToRelative(1f, 1f)
                horizontalLineToRelative(8.38f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(0.3f)
                close()
            }
        }.build()
        return _MailOff20!!
    }

@Suppress("ObjectPropertyName")
private var _MailOff20: ImageVector? = null
