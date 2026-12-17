package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailInboxCheckmark16: ImageVector
    get() {
        if (_MailInboxCheckmark16 != null) {
            return _MailInboxCheckmark16!!
        }
        _MailInboxCheckmark16 = ImageVector.Builder(
            name = "MailInboxCheckmark16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 5.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-2.85f, -1.85f)
                lineTo(9.5f, 6.29f)
                lineToRelative(-0.65f, -0.64f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(1f, 1f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(3f, -3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                close()
                moveTo(14f, 9.75f)
                arcToRelative(5.48f, 5.48f, 0f, false, true, -4.5f, 1.16f)
                curveToRelative(-0.33f, 0.38f, -0.8f, 0.59f, -1.5f, 0.59f)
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
                close()
            }
        }.build()
        return _MailInboxCheckmark16!!
    }

@Suppress("ObjectPropertyName")
private var _MailInboxCheckmark16: ImageVector? = null
