package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.LocalConvenienceStore: ImageVector
    get() {
        if (_LocalConvenienceStore != null) {
            return _LocalConvenienceStore!!
        }
        _LocalConvenienceStore = ImageVector.Builder(
            name = "LocalConvenienceStore",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 7f)
                verticalLineTo(4f)
                horizontalLineTo(5f)
                verticalLineToRelative(3f)
                horizontalLineTo(2f)
                verticalLineToRelative(13f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(8f)
                verticalLineTo(7f)
                horizontalLineToRelative(-3f)
                close()
                moveToRelative(1f, 11f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(-4f)
                horizontalLineTo(8f)
                verticalLineToRelative(4f)
                horizontalLineTo(4f)
                verticalLineTo(9f)
                horizontalLineToRelative(3f)
                verticalLineTo(6f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(9f)
                close()
                moveTo(8f, 8f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(1f)
                horizontalLineTo(8f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(-1f)
                horizontalLineTo(9f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(2f)
                verticalLineTo(7f)
                horizontalLineTo(8f)
                close()
                moveToRelative(7f, 1f)
                horizontalLineToRelative(-1f)
                verticalLineTo(7f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(1f)
                verticalLineTo(7f)
                horizontalLineToRelative(-1f)
                close()
            }
        }.build()
        return _LocalConvenienceStore!!
    }

@Suppress("ObjectPropertyName")
private var _LocalConvenienceStore: ImageVector? = null
