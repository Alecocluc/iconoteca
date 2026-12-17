package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MailInbox48: ImageVector
    get() {
        if (_MailInbox48 != null) {
            return _MailInbox48!!
        }
        _MailInbox48 = ImageVector.Builder(
            name = "MailInbox48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.25f, 6f)
                arcTo(6.25f, 6.25f, 0f, false, false, 6f, 12.25f)
                verticalLineToRelative(23.5f)
                curveTo(6f, 39.2f, 8.8f, 42f, 12.25f, 42f)
                horizontalLineToRelative(23.5f)
                curveTo(39.2f, 42f, 42f, 39.2f, 42f, 35.75f)
                verticalLineToRelative(-23.5f)
                curveTo(42f, 8.8f, 39.2f, 6f, 35.75f, 6f)
                horizontalLineToRelative(-23.5f)
                close()
                moveTo(39.5f, 24f)
                horizontalLineToRelative(-9.75f)
                curveToRelative(-0.69f, 0f, -1.25f, 0.56f, -1.25f, 1.25f)
                verticalLineToRelative(1.25f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                verticalLineToRelative(-1.25f)
                curveToRelative(0f, -0.69f, -0.56f, -1.25f, -1.25f, -1.25f)
                horizontalLineTo(8.5f)
                verticalLineTo(12.25f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 3.75f, -3.75f)
                horizontalLineToRelative(23.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 3.75f, 3.75f)
                verticalLineTo(24f)
                close()
                moveToRelative(-31f, 2.5f)
                horizontalLineTo(17f)
                arcToRelative(7f, 7f, 0f, true, false, 14f, 0f)
                horizontalLineToRelative(8.5f)
                verticalLineToRelative(9.25f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -3.75f, 3.75f)
                horizontalLineToRelative(-23.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -3.75f, -3.75f)
                verticalLineTo(26.5f)
                close()
            }
        }.build()
        return _MailInbox48!!
    }

@Suppress("ObjectPropertyName")
private var _MailInbox48: ImageVector? = null
