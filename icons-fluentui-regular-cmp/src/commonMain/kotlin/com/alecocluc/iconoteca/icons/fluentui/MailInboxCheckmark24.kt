package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MailInboxCheckmark24: ImageVector
    get() {
        if (_MailInboxCheckmark24 != null) {
            return _MailInboxCheckmark24!!
        }
        _MailInboxCheckmark24 = ImageVector.Builder(
            name = "MailInboxCheckmark24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 6.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 11f, 0f)
                close()
                moveToRelative(-2.15f, -2.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineTo(15.5f, 7.79f)
                lineToRelative(-1.65f, -1.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(2f, 2f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(4f, -4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                close()
                moveToRelative(-0.35f, 8.12f)
                verticalLineTo(14f)
                horizontalLineToRelative(-4.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.65f, 0.75f)
                verticalLineToRelative(0.15f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, -4.5f, -0.15f)
                verticalLineToRelative(-0.1f)
                arcTo(0.75f, 0.75f, 0f, false, false, 9f, 14f)
                horizontalLineTo(4.5f)
                verticalLineTo(7.11f)
                curveToRelative(0.08f, -0.9f, 0.83f, -1.61f, 1.75f, -1.61f)
                horizontalLineToRelative(3.83f)
                curveToRelative(0.08f, -0.52f, 0.22f, -1.03f, 0.42f, -1.5f)
                horizontalLineTo(6.07f)
                arcTo(3.25f, 3.25f, 0f, false, false, 3f, 7.26f)
                verticalLineToRelative(11.68f)
                arcTo(3.25f, 3.25f, 0f, false, false, 6.26f, 22f)
                horizontalLineToRelative(11.68f)
                arcTo(3.25f, 3.25f, 0f, false, false, 21f, 18.74f)
                verticalLineToRelative(-7.56f)
                curveToRelative(-0.44f, 0.43f, -0.95f, 0.8f, -1.5f, 1.08f)
                close()
                moveToRelative(-15f, 6.48f)
                verticalLineTo(15.5f)
                horizontalLineToRelative(3.83f)
                lineToRelative(0.04f, 0.19f)
                arcTo(3.75f, 3.75f, 0f, false, false, 12f, 18.5f)
                horizontalLineToRelative(0.2f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 3.48f, -3f)
                horizontalLineToRelative(3.82f)
                verticalLineToRelative(3.39f)
                curveToRelative(-0.08f, 0.9f, -0.83f, 1.61f, -1.75f, 1.61f)
                horizontalLineTo(6.11f)
                curveToRelative(-0.9f, -0.08f, -1.61f, -0.83f, -1.61f, -1.75f)
                close()
            }
        }.build()
        return _MailInboxCheckmark24!!
    }

@Suppress("ObjectPropertyName")
private var _MailInboxCheckmark24: ImageVector? = null
