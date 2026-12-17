package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MailInboxPerson20: ImageVector
    get() {
        if (_MailInboxPerson20 != null) {
            return _MailInboxPerson20!!
        }
        _MailInboxPerson20 = ImageVector.Builder(
            name = "MailInboxPerson20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 3f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(5.04f)
                arcToRelative(3.3f, 3.3f, 0f, false, true, 0.01f, -1f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(3.05f)
                curveToRelative(0.05f, 0.26f, 0.14f, 0.62f, 0.32f, 0.97f)
                curveToRelative(0.18f, 0.38f, 0.47f, 0.76f, 0.9f, 1.06f)
                curveToRelative(0.45f, 0.29f, 1.02f, 0.47f, 1.73f, 0.47f)
                reflectiveCurveToRelative(1.28f, -0.18f, 1.72f, -0.47f)
                curveToRelative(0.35f, -0.24f, 0.6f, -0.53f, 0.79f, -0.83f)
                arcToRelative(3.06f, 3.06f, 0f, false, true, 0.75f, -2.2f)
                horizontalLineToRelative(-0.76f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(0.01f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -0.03f, 0.3f)
                curveToRelative(-0.04f, 0.2f, -0.1f, 0.46f, -0.23f, 0.72f)
                curveToRelative(-0.13f, 0.25f, -0.3f, 0.49f, -0.57f, 0.66f)
                curveToRelative(-0.26f, 0.18f, -0.63f, 0.31f, -1.17f, 0.31f)
                curveToRelative(-0.54f, 0f, -0.9f, -0.13f, -1.17f, -0.3f)
                arcToRelative(1.7f, 1.7f, 0f, false, true, -0.57f, -0.67f)
                arcTo(2.57f, 2.57f, 0f, false, true, 8f, 10.5f)
                verticalLineToRelative(-0.01f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineTo(4f)
                verticalLineTo(6f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(3.04f)
                curveToRelative(0.36f, 0.06f, 0.7f, 0.19f, 1f, 0.36f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineTo(6f)
                close()
                moveToRelative(11.5f, 9f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                close()
                moveToRelative(1.5f, 4.5f)
                curveToRelative(0f, 1.25f, -1f, 2.5f, -3.5f, 2.5f)
                reflectiveCurveTo(12f, 17.75f, 12f, 16.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(4f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                close()
            }
        }.build()
        return _MailInboxPerson20!!
    }

@Suppress("ObjectPropertyName")
private var _MailInboxPerson20: ImageVector? = null
