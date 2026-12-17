package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MailAlert32: ImageVector
    get() {
        if (_MailAlert32 != null) {
            return _MailAlert32!!
        }
        _MailAlert32 = ImageVector.Builder(
            name = "MailAlert32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.73f, 5f)
                arcToRelative(5f, 5f, 0f, false, true, 9.77f, 1.5f)
                verticalLineToRelative(2.66f)
                lineToRelative(2.3f, 2.6f)
                curveToRelative(0.43f, 0.46f, 0.11f, 1.2f, -0.5f, 1.24f)
                horizontalLineTo(17.7f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.5f, -1.25f)
                lineToRelative(2.3f, -2.6f)
                verticalLineTo(6.5f)
                arcToRelative(5f, 5f, 0f, false, true, 0.23f, -1.5f)
                close()
                moveToRelative(2.9f, 10.56f)
                curveToRelative(0.41f, 0.57f, 1.1f, 0.94f, 1.87f, 0.94f)
                arcToRelative(2.2f, 2.2f, 0f, false, false, 2.25f, -2f)
                horizontalLineToRelative(-4.5f)
                curveToRelative(0.03f, 0.4f, 0.17f, 0.75f, 0.39f, 1.06f)
                close()
                moveTo(6.5f, 7f)
                horizontalLineTo(18f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.52f, 0.06f, -1.02f, 0.17f, -1.5f)
                horizontalLineTo(6.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 2f, 9.5f)
                verticalLineToRelative(13f)
                arcTo(4.5f, 4.5f, 0f, false, false, 6.5f, 27f)
                horizontalLineToRelative(19f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.5f)
                verticalLineToRelative(-8f)
                horizontalLineToRelative(-1.75f)
                verticalLineToRelative(0.1f)
                curveToRelative(-0.03f, 0.38f, -0.12f, 0.74f, -0.25f, 1.07f)
                verticalLineToRelative(6.83f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-19f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4f, 22.5f)
                verticalLineToRelative(-9.83f)
                lineToRelative(11.53f, 6.21f)
                arcToRelative(1f, 1f, 0f, false, false, 0.94f, 0f)
                lineToRelative(4.84f, -2.6f)
                arcToRelative(3.54f, 3.54f, 0f, false, true, -0.55f, -1.68f)
                verticalLineToRelative(-0.1f)
                horizontalLineToRelative(-0.37f)
                lineTo(16f, 16.86f)
                lineTo(4f, 10.4f)
                verticalLineToRelative(-0.9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 6.5f, 7f)
                close()
            }
        }.build()
        return _MailAlert32!!
    }

@Suppress("ObjectPropertyName")
private var _MailAlert32: ImageVector? = null
