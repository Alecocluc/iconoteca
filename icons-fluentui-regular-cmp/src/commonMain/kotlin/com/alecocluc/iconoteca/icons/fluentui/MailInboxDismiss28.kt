package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MailInboxDismiss28: ImageVector
    get() {
        if (_MailInboxDismiss28 != null) {
            return _MailInboxDismiss28!!
        }
        _MailInboxDismiss28 = ImageVector.Builder(
            name = "MailInboxDismiss28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(26f, 7.5f)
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
                lineTo(20.21f, 7.5f)
                lineToRelative(2.64f, -2.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineTo(19.5f, 6.79f)
                lineToRelative(-2.65f, -2.64f)
                close()
                moveTo(25f, 22.75f)
                verticalLineTo(12.6f)
                curveToRelative(-0.44f, 0.48f, -0.95f, 0.9f, -1.5f, 1.25f)
                verticalLineTo(16f)
                horizontalLineToRelative(-6.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.65f, 0.75f)
                arcToRelative(2.75f, 2.75f, 0f, true, true, -5.5f, 0f)
                verticalLineToRelative(-0.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.65f)
                horizontalLineToRelative(-6f)
                verticalLineTo(7.25f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(6.02f)
                curveToRelative(0.14f, -0.53f, 0.35f, -1.03f, 0.6f, -1.5f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, false, 3f, 7.25f)
                verticalLineToRelative(15.5f)
                curveTo(3f, 24.55f, 4.46f, 26f, 6.25f, 26f)
                horizontalLineToRelative(15.5f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                close()
                moveToRelative(-20.5f, 0f)
                verticalLineTo(17.5f)
                horizontalLineToRelative(5.32f)
                lineToRelative(0.04f, 0.2f)
                arcTo(4.25f, 4.25f, 0f, false, false, 14f, 21f)
                horizontalLineToRelative(0.21f)
                curveToRelative(2f, -0.1f, 3.63f, -1.58f, 3.97f, -3.5f)
                horizontalLineToRelative(5.32f)
                verticalLineToRelative(5.25f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineTo(6.25f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                close()
            }
        }.build()
        return _MailInboxDismiss28!!
    }

@Suppress("ObjectPropertyName")
private var _MailInboxDismiss28: ImageVector? = null
