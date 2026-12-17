package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MailInboxPerson16: ImageVector
    get() {
        if (_MailInboxPerson16 != null) {
            return _MailInboxPerson16!!
        }
        _MailInboxPerson16 = ImageVector.Builder(
            name = "MailInboxPerson16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 2f)
                horizontalLineToRelative(7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 14f, 4.5f)
                verticalLineTo(6f)
                horizontalLineToRelative(-1f)
                verticalLineTo(4.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-7f)
                curveTo(3.67f, 3f, 3f, 3.67f, 3f, 4.5f)
                verticalLineTo(8f)
                horizontalLineToRelative(2.5f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                arcToRelative(2.55f, 2.55f, 0f, false, false, 0.26f, 1.03f)
                curveToRelative(0.3f, 0.61f, 0.84f, 0.97f, 1.74f, 0.97f)
                curveToRelative(0.77f, 0f, 1.28f, -0.26f, 1.6f, -0.73f)
                curveToRelative(0.1f, 0.36f, 0.25f, 0.7f, 0.47f, 0.98f)
                curveToRelative(-0.5f, 0.48f, -1.19f, 0.75f, -2.07f, 0.75f)
                curveToRelative(-1.29f, 0f, -2.16f, -0.58f, -2.63f, -1.53f)
                arcToRelative(3.54f, 3.54f, 0f, false, true, -0.3f, -0.8f)
                lineTo(5.05f, 9f)
                horizontalLineTo(3f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(3.55f)
                arcToRelative(2.51f, 2.51f, 0f, false, false, -0.01f, 1f)
                horizontalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 11.5f)
                verticalLineToRelative(-7f)
                close()
                moveTo(14.5f, 9f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                close()
                moveToRelative(1.5f, 4.5f)
                curveToRelative(0f, 1.25f, -1f, 2.5f, -3.5f, 2.5f)
                reflectiveCurveTo(9f, 14.75f, 9f, 13.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(4f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                close()
            }
        }.build()
        return _MailInboxPerson16!!
    }

@Suppress("ObjectPropertyName")
private var _MailInboxPerson16: ImageVector? = null
