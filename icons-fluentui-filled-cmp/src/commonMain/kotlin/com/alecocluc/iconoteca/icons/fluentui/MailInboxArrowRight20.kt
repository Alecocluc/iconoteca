package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailInboxArrowRight20: ImageVector
    get() {
        if (_MailInboxArrowRight20 != null) {
            return _MailInboxArrowRight20!!
        }
        _MailInboxArrowRight20 = ImageVector.Builder(
            name = "MailInboxArrowRight20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 11f)
                verticalLineToRelative(-0.6f)
                curveToRelative(0.36f, -0.18f, 0.7f, -0.4f, 1f, -0.66f)
                verticalLineTo(15f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineTo(7f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(2.2f)
                curveToRelative(-0.08f, 0.32f, -0.15f, 0.66f, -0.18f, 1f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(3.5f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(0.01f)
                arcToRelative(1.64f, 1.64f, 0f, false, false, 0.03f, 0.3f)
                curveToRelative(0.04f, 0.2f, 0.1f, 0.46f, 0.23f, 0.72f)
                curveToRelative(0.13f, 0.25f, 0.3f, 0.49f, 0.57f, 0.66f)
                curveToRelative(0.26f, 0.18f, 0.63f, 0.31f, 1.17f, 0.31f)
                curveToRelative(0.54f, 0f, 0.9f, -0.13f, 1.17f, -0.3f)
                curveToRelative(0.26f, -0.18f, 0.44f, -0.42f, 0.57f, -0.67f)
                arcTo(2.57f, 2.57f, 0f, false, false, 12f, 11.5f)
                verticalLineToRelative(-0.01f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineTo(16f)
                close()
                moveToRelative(2f, -5.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 9f, 0f)
                close()
                moveToRelative(-4.15f, 2.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineTo(14.29f, 6f)
                horizontalLineTo(11.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(2.8f)
                lineToRelative(-1.15f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.7f)
                lineToRelative(2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.15f, 0.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.14f, 0.35f)
                lineToRelative(-2f, 2f)
                close()
            }
        }.build()
        return _MailInboxArrowRight20!!
    }

@Suppress("ObjectPropertyName")
private var _MailInboxArrowRight20: ImageVector? = null
