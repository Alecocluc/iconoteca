package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.AlertBadge32: ImageVector
    get() {
        if (_AlertBadge32 != null) {
            return _AlertBadge32!!
        }
        _AlertBadge32 = ImageVector.Builder(
            name = "AlertBadge32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 13f)
                arcToRelative(9f, 9f, 0f, false, true, 14.08f, -7.43f)
                arcTo(4.49f, 4.49f, 0f, false, false, 25f, 13.4f)
                verticalLineToRelative(3.42f)
                lineToRelative(1.93f, 4.82f)
                arcTo(1f, 1f, 0f, false, true, 26f, 23f)
                horizontalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, true, -0.93f, -1.37f)
                lineTo(7f, 16.8f)
                verticalLineTo(13f)
                close()
                moveToRelative(5.12f, 12f)
                arcToRelative(3.99f, 3.99f, 0f, false, false, 7.76f, 0f)
                horizontalLineToRelative(-7.76f)
                close()
                moveTo(24f, 12f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, -6f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, 6f)
                close()
            }
        }.build()
        return _AlertBadge32!!
    }

@Suppress("ObjectPropertyName")
private var _AlertBadge32: ImageVector? = null
