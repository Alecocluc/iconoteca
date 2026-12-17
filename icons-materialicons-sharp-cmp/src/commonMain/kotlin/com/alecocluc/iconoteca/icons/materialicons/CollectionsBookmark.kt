package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.CollectionsBookmark: ImageVector
    get() {
        if (_CollectionsBookmark != null) {
            return _CollectionsBookmark!!
        }
        _CollectionsBookmark = ImageVector.Builder(
            name = "CollectionsBookmark",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 6f)
                horizontalLineTo(2f)
                verticalLineToRelative(16f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(-2f)
                horizontalLineTo(4f)
                verticalLineTo(6f)
                close()
                moveToRelative(18f, -4f)
                horizontalLineTo(6f)
                verticalLineToRelative(16f)
                horizontalLineToRelative(16f)
                verticalLineTo(2f)
                close()
                moveToRelative(-2f, 10f)
                lineToRelative(-2.5f, -1.5f)
                lineTo(15f, 12f)
                verticalLineTo(4f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(8f)
                close()
            }
        }.build()
        return _CollectionsBookmark!!
    }

@Suppress("ObjectPropertyName")
private var _CollectionsBookmark: ImageVector? = null
