package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MailInbox16: ImageVector
    get() {
        if (_MailInbox16 != null) {
            return _MailInbox16!!
        }
        _MailInbox16 = ImageVector.Builder(
            name = "MailInbox16",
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
                horizontalLineToRelative(7f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 11.5f, 2f)
                horizontalLineToRelative(-7f)
                close()
                moveTo(13f, 8f)
                horizontalLineToRelative(-2.59f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.41f, 0.5f)
                curveToRelative(0f, 0.05f, 0f, 0.16f, -0.03f, 0.3f)
                curveToRelative(-0.04f, 0.26f, -0.12f, 0.5f, -0.23f, 0.73f)
                curveToRelative(-0.3f, 0.61f, -0.84f, 0.97f, -1.74f, 0.97f)
                reflectiveCurveToRelative(-1.43f, -0.36f, -1.74f, -0.97f)
                arcTo(2.55f, 2.55f, 0f, false, true, 6f, 8.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineTo(3f)
                verticalLineTo(4.5f)
                curveTo(3f, 3.67f, 3.67f, 3f, 4.5f, 3f)
                horizontalLineToRelative(7f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineTo(8f)
                close()
                moveTo(3f, 9f)
                horizontalLineToRelative(2.04f)
                lineToRelative(0.04f, 0.17f)
                curveToRelative(0.06f, 0.26f, 0.15f, 0.53f, 0.29f, 0.8f)
                curveToRelative(0.47f, 0.95f, 1.34f, 1.53f, 2.63f, 1.53f)
                curveToRelative(1.29f, 0f, 2.16f, -0.58f, 2.63f, -1.53f)
                lineToRelative(0.1f, -0.2f)
                curveToRelative(0.09f, -0.2f, 0.15f, -0.4f, 0.2f, -0.6f)
                lineToRelative(0.03f, -0.17f)
                horizontalLineTo(13f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-7f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 11.5f)
                verticalLineTo(9f)
                close()
            }
        }.build()
        return _MailInbox16!!
    }

@Suppress("ObjectPropertyName")
private var _MailInbox16: ImageVector? = null
