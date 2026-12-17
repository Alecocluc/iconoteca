package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.BookmarkBorder: ImageVector
    get() {
        if (_BookmarkBorder != null) {
            return _BookmarkBorder!!
        }
        _BookmarkBorder = ImageVector.Builder(
            name = "BookmarkBorder",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 3f)
                horizontalLineTo(5f)
                verticalLineToRelative(18f)
                lineToRelative(7f, -3f)
                lineToRelative(7f, 3f)
                verticalLineTo(3f)
                close()
                moveToRelative(-2f, 15f)
                lineToRelative(-5f, -2.18f)
                lineTo(7f, 18f)
                verticalLineTo(5f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(13f)
                close()
            }
        }.build()
        return _BookmarkBorder!!
    }

@Suppress("ObjectPropertyName")
private var _BookmarkBorder: ImageVector? = null
