package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailInboxPerson16: ImageVector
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
                moveTo(4.5f, 2f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 4.5f)
                verticalLineToRelative(7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 14f)
                horizontalLineToRelative(3.54f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.23f, -2.99f)
                arcToRelative(3f, 3f, 0f, false, true, -0.67f, -1.24f)
                curveToRelative(-0.32f, 0.47f, -0.83f, 0.73f, -1.6f, 0.73f)
                curveToRelative(-0.9f, 0f, -1.43f, -0.36f, -1.74f, -0.97f)
                arcTo(2.55f, 2.55f, 0f, false, true, 6f, 8.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineTo(3f)
                verticalLineTo(4.5f)
                curveTo(3f, 3.67f, 3.67f, 3f, 4.5f, 3f)
                horizontalLineToRelative(7f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineTo(6f)
                horizontalLineToRelative(1f)
                verticalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 11.5f, 2f)
                horizontalLineToRelative(-7f)
                close()
                moveToRelative(10f, 7f)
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
