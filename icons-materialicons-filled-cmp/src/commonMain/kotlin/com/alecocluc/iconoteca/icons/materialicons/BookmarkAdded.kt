package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.BookmarkAdded: ImageVector
    get() {
        if (_BookmarkAdded != null) {
            return _BookmarkAdded!!
        }
        _BookmarkAdded = ImageVector.Builder(
            name = "BookmarkAdded",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(19f, 21f)
                lineToRelative(-7f, -3f)
                lineToRelative(-7f, 3f)
                verticalLineTo(5f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(7f)
                arcToRelative(5.002f, 5.002f, 0f, false, false, 5f, 7.9f)
                verticalLineTo(21f)
                close()
                moveTo(17.83f, 9f)
                lineTo(15f, 6.17f)
                lineToRelative(1.41f, -1.41f)
                lineToRelative(1.41f, 1.41f)
                lineToRelative(3.54f, -3.54f)
                lineToRelative(1.41f, 1.41f)
                lineTo(17.83f, 9f)
                close()
            }
        }.build()
        return _BookmarkAdded!!
    }

@Suppress("ObjectPropertyName")
private var _BookmarkAdded: ImageVector? = null
