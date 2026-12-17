package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MailInboxCheckmark28: ImageVector
    get() {
        if (_MailInboxCheckmark28 != null) {
            return _MailInboxCheckmark28!!
        }
        _MailInboxCheckmark28 = ImageVector.Builder(
            name = "MailInboxCheckmark28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23.5f, 16f)
                verticalLineToRelative(-2.15f)
                arcTo(7.54f, 7.54f, 0f, false, false, 25f, 12.6f)
                verticalLineToRelative(10.15f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 22.75f)
                verticalLineTo(7.25f)
                curveTo(3f, 5.45f, 4.46f, 4f, 6.25f, 4f)
                horizontalLineToRelative(6.62f)
                curveToRelative(-0.25f, 0.47f, -0.46f, 0.97f, -0.6f, 1.5f)
                horizontalLineTo(6.25f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineTo(16f)
                horizontalLineToRelative(6f)
                curveToRelative(0.38f, 0f, 0.7f, 0.28f, 0.74f, 0.65f)
                lineToRelative(0.01f, 0.1f)
                arcToRelative(2.75f, 2.75f, 0f, true, false, 5.5f, 0f)
                curveToRelative(0f, -0.38f, 0.28f, -0.7f, 0.65f, -0.74f)
                lineToRelative(0.1f, -0.01f)
                horizontalLineToRelative(6f)
                close()
                moveToRelative(-19f, 6.75f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(15.5f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineTo(17.5f)
                horizontalLineToRelative(-5.32f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, -3.96f, 3.5f)
                horizontalLineTo(14f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, -4.14f, -3.3f)
                lineToRelative(-0.04f, -0.2f)
                horizontalLineTo(4.5f)
                verticalLineToRelative(5.25f)
                close()
                moveToRelative(15f, -8.75f)
                arcToRelative(6.5f, 6.5f, 0f, true, false, 0f, -13f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, 0f, 13f)
                close()
                moveToRelative(3.85f, -8.65f)
                lineToRelative(-5f, 5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.7f)
                lineTo(18f, 9.29f)
                lineToRelative(4.65f, -4.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.7f)
                close()
            }
        }.build()
        return _MailInboxCheckmark28!!
    }

@Suppress("ObjectPropertyName")
private var _MailInboxCheckmark28: ImageVector? = null
