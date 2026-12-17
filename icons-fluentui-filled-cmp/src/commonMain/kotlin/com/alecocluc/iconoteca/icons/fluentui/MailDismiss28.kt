package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailDismiss28: ImageVector
    get() {
        if (_MailDismiss28 != null) {
            return _MailDismiss28!!
        }
        _MailDismiss28 = ImageVector.Builder(
            name = "MailDismiss28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(27f, 7.5f)
                arcToRelative(6.5f, 6.5f, 0f, true, true, -13f, 0f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, 13f, 0f)
                close()
                moveToRelative(-9.15f, -3.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(2.64f, 2.65f)
                lineToRelative(-2.64f, 2.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(2.65f, -2.64f)
                lineToRelative(2.65f, 2.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineTo(21.21f, 7.5f)
                lineToRelative(2.64f, -2.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineTo(20.5f, 6.79f)
                lineToRelative(-2.65f, -2.64f)
                close()
                moveTo(20.5f, 15f)
                curveToRelative(1.69f, 0f, 3.25f, -0.56f, 4.5f, -1.5f)
                verticalLineToRelative(6.25f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3.07f, 3.24f)
                lineToRelative(-0.18f, 0.01f)
                horizontalLineTo(6.25f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3.24f, -3.07f)
                lineTo(3f, 19.75f)
                verticalLineToRelative(-9.63f)
                lineToRelative(10.65f, 5.55f)
                curveToRelative(0.22f, 0.1f, 0.48f, 0.1f, 0.7f, 0f)
                lineToRelative(2.8f, -1.46f)
                curveToRelative(1f, 0.5f, 2.14f, 0.79f, 3.35f, 0.79f)
                close()
                moveTo(6.25f, 5f)
                horizontalLineToRelative(7.18f)
                arcToRelative(7.49f, 7.49f, 0f, false, false, 2.28f, 8.27f)
                lineToRelative(-1.71f, 0.88f)
                lineTo(3f, 8.43f)
                verticalLineToRelative(-0.18f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 3.07f, -3.24f)
                lineTo(6.25f, 5f)
                close()
            }
        }.build()
        return _MailDismiss28!!
    }

@Suppress("ObjectPropertyName")
private var _MailDismiss28: ImageVector? = null
