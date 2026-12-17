package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MailInboxArrowDown16: ImageVector
    get() {
        if (_MailInboxArrowDown16 != null) {
            return _MailInboxArrowDown16!!
        }
        _MailInboxArrowDown16 = ImageVector.Builder(
            name = "MailInboxArrowDown16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.62f, 11f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, -1.13f, -0.1f)
                curveToRelative(-0.32f, 0.39f, -0.8f, 0.6f, -1.49f, 0.6f)
                curveToRelative(-0.9f, 0f, -1.43f, -0.36f, -1.74f, -0.97f)
                arcTo(2.55f, 2.55f, 0f, false, true, 6f, 9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineTo(3f)
                verticalLineTo(5.5f)
                curveTo(3f, 4.67f, 3.67f, 4f, 4.5f, 4f)
                horizontalLineToRelative(0.7f)
                curveToRelative(0.1f, -0.35f, 0.24f, -0.68f, 0.4f, -1f)
                horizontalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 5.5f)
                verticalLineToRelative(7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 15f)
                horizontalLineToRelative(7f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineTo(9.74f)
                curveToRelative(-0.3f, 0.26f, -0.64f, 0.48f, -1f, 0.66f)
                verticalLineToRelative(2.1f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-7f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 12.5f)
                verticalLineTo(10f)
                horizontalLineToRelative(2.04f)
                lineToRelative(0.04f, 0.17f)
                curveToRelative(0.06f, 0.26f, 0.15f, 0.53f, 0.29f, 0.8f)
                curveToRelative(0.47f, 0.95f, 1.34f, 1.53f, 2.63f, 1.53f)
                curveToRelative(1.28f, 0f, 2.15f, -0.57f, 2.62f, -1.5f)
                close()
                moveToRelative(-0.12f, -1f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 0f, -9f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 0f, 9f)
                close()
                moveTo(8.15f, 5.85f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineTo(10f, 6.29f)
                verticalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(2.8f)
                lineToRelative(1.15f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.7f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.35f, 0.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.35f, -0.14f)
                lineToRelative(-2f, -2f)
                close()
            }
        }.build()
        return _MailInboxArrowDown16!!
    }

@Suppress("ObjectPropertyName")
private var _MailInboxArrowDown16: ImageVector? = null
