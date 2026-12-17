package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailAlert20: ImageVector
    get() {
        if (_MailAlert20 != null) {
            return _MailAlert20!!
        }
        _MailAlert20 = ImageVector.Builder(
            name = "MailAlert20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.5f, 4f)
                arcToRelative(3f, 3f, 0f, false, true, 6f, 0f)
                verticalLineToRelative(2f)
                lineToRelative(1.32f, 1.12f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.33f, 0.88f)
                horizontalLineTo(10.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.32f, -0.88f)
                lineTo(11.5f, 6f)
                verticalLineTo(4f)
                close()
                moveToRelative(3f, 6f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.42f, -1f)
                horizontalLineToRelative(2.83f)
                curveToRelative(-0.2f, 0.58f, -0.76f, 1f, -1.41f, 1f)
                close()
                moveToRelative(-4f, -4.46f)
                lineToRelative(-0.97f, 0.82f)
                arcTo(1.5f, 1.5f, 0f, false, false, 10.5f, 9f)
                horizontalLineToRelative(1.52f)
                lineToRelative(0.12f, 0.33f)
                lineToRelative(0.11f, 0.27f)
                lineTo(10f, 10.92f)
                lineToRelative(-7.98f, -4.7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 4f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(1.54f)
                close()
                moveToRelative(-0.25f, 6.4f)
                lineToRelative(2.62f, -1.55f)
                arcToRelative(2.49f, 2.49f, 0f, false, false, 3.99f, -1.06f)
                lineToRelative(0.11f, -0.33f)
                horizontalLineTo(18f)
                verticalLineToRelative(5.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-11f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 14.5f)
                verticalLineTo(7.37f)
                lineToRelative(7.75f, 4.56f)
                curveToRelative(0.15f, 0.1f, 0.35f, 0.1f, 0.5f, 0f)
                close()
            }
        }.build()
        return _MailAlert20!!
    }

@Suppress("ObjectPropertyName")
private var _MailAlert20: ImageVector? = null
