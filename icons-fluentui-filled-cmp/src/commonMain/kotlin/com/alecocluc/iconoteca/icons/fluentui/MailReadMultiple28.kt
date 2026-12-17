package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailReadMultiple28: ImageVector
    get() {
        if (_MailReadMultiple28 != null) {
            return _MailReadMultiple28!!
        }
        _MailReadMultiple28 = ImageVector.Builder(
            name = "MailReadMultiple28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.35f, 2.69f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.7f, 0f)
                lineTo(4.2f, 7.12f)
                curveToRelative(-0.39f, 0.2f, -0.7f, 0.5f, -0.9f, 0.87f)
                lineToRelative(9.7f, 5.16f)
                lineToRelative(9.7f, -5.16f)
                curveToRelative(-0.2f, -0.36f, -0.51f, -0.67f, -0.9f, -0.87f)
                lineToRelative(-8.45f, -4.43f)
                close()
                moveTo(3f, 17.75f)
                verticalLineTo(9.54f)
                lineToRelative(9.65f, 5.12f)
                curveToRelative(0.22f, 0.12f, 0.48f, 0.12f, 0.7f, 0f)
                lineTo(23f, 9.54f)
                verticalLineToRelative(8.21f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 17.75f)
                close()
                moveTo(6.01f, 22f)
                curveToRelative(0.58f, 0.9f, 1.59f, 1.5f, 2.74f, 1.5f)
                horizontalLineToRelative(11.5f)
                curveToRelative(2.9f, 0f, 5.25f, -2.35f, 5.25f, -5.25f)
                verticalLineToRelative(-7.5f)
                curveToRelative(0f, -1.15f, -0.6f, -2.16f, -1.5f, -2.74f)
                verticalLineToRelative(10.24f)
                arcTo(3.75f, 3.75f, 0f, false, true, 20.25f, 22f)
                horizontalLineTo(6.01f)
                close()
            }
        }.build()
        return _MailReadMultiple28!!
    }

@Suppress("ObjectPropertyName")
private var _MailReadMultiple28: ImageVector? = null
