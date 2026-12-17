package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Mailbox20: ImageVector
    get() {
        if (_Mailbox20 != null) {
            return _Mailbox20!!
        }
        _Mailbox20 = ImageVector.Builder(
            name = "Mailbox20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.5f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineTo(7f)
                verticalLineToRelative(3f)
                horizontalLineTo(5.5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 2f, 11.5f)
                verticalLineTo(17f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(14f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-5.5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 14.5f, 8f)
                horizontalLineTo(8f)
                verticalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-4f)
                close()
                moveTo(7f, 9f)
                verticalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(9f)
                horizontalLineToRelative(4.05f)
                arcTo(3.49f, 3.49f, 0f, false, false, 11f, 11.5f)
                verticalLineTo(17f)
                horizontalLineTo(3f)
                verticalLineToRelative(-5.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5.5f, 9f)
                horizontalLineTo(7f)
                close()
                moveToRelative(10f, 2.5f)
                verticalLineTo(17f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(-5.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 5f, 0f)
                close()
                moveToRelative(-3f, -0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-1f)
                close()
            }
        }.build()
        return _Mailbox20!!
    }

@Suppress("ObjectPropertyName")
private var _Mailbox20: ImageVector? = null
