package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.MarkAsUnread: ImageVector
    get() {
        if (_MarkAsUnread != null) {
            return _MarkAsUnread!!
        }
        _MarkAsUnread = ImageVector.Builder(
            name = "MarkAsUnread",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.23f, 7f)
                horizontalLineToRelative(4.12f)
                lineTo(10.5f, 2f)
                lineTo(2f, 6.21f)
                verticalLineTo(17f)
                horizontalLineToRelative(2f)
                verticalLineTo(7.4f)
                lineTo(10.5f, 4f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 8f)
                verticalLineToRelative(13f)
                horizontalLineToRelative(17f)
                verticalLineTo(8f)
                horizontalLineTo(5f)
                close()
                moveToRelative(15f, 4f)
                lineToRelative(-6.5f, 3.33f)
                lineTo(7f, 12f)
                verticalLineToRelative(-2f)
                lineToRelative(6.5f, 3.33f)
                lineTo(20f, 10f)
                verticalLineToRelative(2f)
                close()
            }
        }.build()
        return _MarkAsUnread!!
    }

@Suppress("ObjectPropertyName")
private var _MarkAsUnread: ImageVector? = null
