package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MailAlert24: ImageVector
    get() {
        if (_MailAlert24 != null) {
            return _MailAlert24!!
        }
        _MailAlert24 = ImageVector.Builder(
            name = "MailAlert24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.5f, 1f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(3f)
                lineToRelative(-0.95f, 0.8f)
                curveToRelative(-0.3f, 0.26f, -0.46f, 0.39f, -0.5f, 0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.24f, 0.65f)
                curveToRelative(0.1f, 0.05f, 0.3f, 0.05f, 0.7f, 0.05f)
                horizontalLineToRelative(9.02f)
                curveToRelative(0.4f, 0f, 0.6f, 0f, 0.7f, -0.05f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.25f, -0.66f)
                curveToRelative(-0.05f, -0.1f, -0.2f, -0.23f, -0.5f, -0.49f)
                lineTo(21.5f, 8f)
                verticalLineTo(5f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                close()
                moveTo(19f, 11f)
                curveToRelative(-0.22f, 0.58f, -0.8f, 1f, -1.5f, 1f)
                curveToRelative(-0.69f, 0f, -1.28f, -0.42f, -1.5f, -1f)
                horizontalLineToRelative(3f)
                close()
                moveToRelative(3f, 5.75f)
                verticalLineTo(11f)
                horizontalLineToRelative(-1.5f)
                verticalLineToRelative(5.89f)
                curveToRelative(-0.08f, 0.9f, -0.83f, 1.61f, -1.75f, 1.61f)
                horizontalLineTo(5.11f)
                curveToRelative(-0.9f, -0.08f, -1.61f, -0.83f, -1.61f, -1.75f)
                verticalLineTo(9.37f)
                lineToRelative(8.15f, 4.3f)
                lineToRelative(0.1f, 0.04f)
                curveToRelative(0.2f, 0.07f, 0.41f, 0.05f, 0.6f, -0.05f)
                lineToRelative(3.1f, -1.63f)
                curveToRelative(-0.16f, -0.2f, -0.3f, -0.43f, -0.39f, -0.68f)
                lineToRelative(-0.13f, -0.35f)
                horizontalLineToRelative(-0.74f)
                lineTo(12f, 12.15f)
                lineTo(3.5f, 7.68f)
                verticalLineTo(7.1f)
                curveToRelative(0.08f, -0.9f, 0.83f, -1.61f, 1.75f, -1.61f)
                horizontalLineToRelative(7.25f)
                verticalLineTo(5f)
                curveToRelative(0f, -0.34f, 0.03f, -0.68f, 0.1f, -1f)
                horizontalLineTo(5.07f)
                arcTo(3.25f, 3.25f, 0f, false, false, 2f, 7.26f)
                verticalLineToRelative(9.68f)
                arcTo(3.25f, 3.25f, 0f, false, false, 5.26f, 20f)
                horizontalLineToRelative(13.68f)
                arcTo(3.25f, 3.25f, 0f, false, false, 22f, 16.74f)
                close()
            }
        }.build()
        return _MailAlert24!!
    }

@Suppress("ObjectPropertyName")
private var _MailAlert24: ImageVector? = null
