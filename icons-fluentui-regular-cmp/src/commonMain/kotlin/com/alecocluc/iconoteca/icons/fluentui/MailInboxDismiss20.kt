package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MailInboxDismiss20: ImageVector
    get() {
        if (_MailInboxDismiss20 != null) {
            return _MailInboxDismiss20!!
        }
        _MailInboxDismiss20 = ImageVector.Builder(
            name = "MailInboxDismiss20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 5.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-2.65f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineTo(13.5f, 4.79f)
                lineToRelative(-1.15f, -1.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(1.14f, 1.15f)
                lineToRelative(-1.14f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(1.15f, -1.14f)
                lineToRelative(1.15f, 1.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineTo(14.21f, 5.5f)
                lineToRelative(1.14f, -1.15f)
                close()
                moveTo(6f, 5f)
                horizontalLineToRelative(2.02f)
                curveToRelative(0.03f, -0.34f, 0.1f, -0.68f, 0.19f, -1f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineTo(9.74f)
                curveToRelative(-0.3f, 0.26f, -0.64f, 0.48f, -1f, 0.66f)
                verticalLineToRelative(0.6f)
                horizontalLineToRelative(-3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(0.01f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -0.03f, 0.3f)
                curveToRelative(-0.04f, 0.2f, -0.1f, 0.46f, -0.23f, 0.72f)
                curveToRelative(-0.13f, 0.25f, -0.3f, 0.49f, -0.57f, 0.66f)
                curveToRelative(-0.26f, 0.18f, -0.63f, 0.31f, -1.17f, 0.31f)
                curveToRelative(-0.54f, 0f, -0.9f, -0.13f, -1.17f, -0.3f)
                arcToRelative(1.7f, 1.7f, 0f, false, true, -0.57f, -0.67f)
                arcTo(2.57f, 2.57f, 0f, false, true, 8f, 11.5f)
                verticalLineToRelative(-0.01f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineTo(4f)
                verticalLineTo(7f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                close()
                moveToRelative(-2f, 7f)
                horizontalLineToRelative(3.05f)
                curveToRelative(0.05f, 0.26f, 0.14f, 0.62f, 0.32f, 0.97f)
                curveToRelative(0.18f, 0.38f, 0.47f, 0.76f, 0.9f, 1.06f)
                curveToRelative(0.45f, 0.29f, 1.02f, 0.47f, 1.73f, 0.47f)
                reflectiveCurveToRelative(1.28f, -0.18f, 1.72f, -0.47f)
                curveToRelative(0.44f, -0.3f, 0.73f, -0.68f, 0.91f, -1.06f)
                curveToRelative(0.18f, -0.35f, 0.27f, -0.7f, 0.32f, -0.97f)
                horizontalLineTo(16f)
                verticalLineToRelative(3f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineToRelative(-3f)
                close()
            }
        }.build()
        return _MailInboxDismiss20!!
    }

@Suppress("ObjectPropertyName")
private var _MailInboxDismiss20: ImageVector? = null
