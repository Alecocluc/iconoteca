package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.BookmarkRemove: ImageVector
    get() {
        if (_BookmarkRemove != null) {
            return _BookmarkRemove!!
        }
        _BookmarkRemove = ImageVector.Builder(
            name = "BookmarkRemove",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 7f)
                horizontalLineToRelative(-6f)
                verticalLineTo(5f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(-2f, 3.9f)
                curveToRelative(-0.64f, 0.13f, -1.32f, 0.14f, -2.02f, 0f)
                curveToRelative(-1.91f, -0.38f, -3.47f, -1.92f, -3.87f, -3.83f)
                arcTo(5.02f, 5.02f, 0f, false, true, 14f, 3f)
                horizontalLineTo(5f)
                verticalLineToRelative(18f)
                lineToRelative(7f, -3f)
                lineToRelative(7f, 3f)
                verticalLineTo(10.9f)
                close()
            }
        }.build()
        return _BookmarkRemove!!
    }

@Suppress("ObjectPropertyName")
private var _BookmarkRemove: ImageVector? = null
