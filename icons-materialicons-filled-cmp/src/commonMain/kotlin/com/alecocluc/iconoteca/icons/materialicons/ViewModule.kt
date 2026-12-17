package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.ViewModule: ImageVector
    get() {
        if (_ViewModule != null) {
            return _ViewModule!!
        }
        _ViewModule = ImageVector.Builder(
            name = "ViewModule",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.67f, 5f)
                verticalLineToRelative(6.5f)
                horizontalLineTo(9.33f)
                verticalLineTo(5f)
                horizontalLineToRelative(5.34f)
                close()
                moveToRelative(1f, 6.5f)
                horizontalLineTo(21f)
                verticalLineTo(5f)
                horizontalLineToRelative(-5.33f)
                verticalLineToRelative(6.5f)
                close()
                moveToRelative(-1f, 7.5f)
                verticalLineToRelative(-6.5f)
                horizontalLineTo(9.33f)
                verticalLineTo(19f)
                horizontalLineToRelative(5.34f)
                close()
                moveToRelative(1f, -6.5f)
                verticalLineTo(19f)
                horizontalLineTo(21f)
                verticalLineToRelative(-6.5f)
                horizontalLineToRelative(-5.33f)
                close()
                moveToRelative(-7.34f, 0f)
                horizontalLineTo(3f)
                verticalLineTo(19f)
                horizontalLineToRelative(5.33f)
                verticalLineToRelative(-6.5f)
                close()
                moveToRelative(0f, -1f)
                verticalLineTo(5f)
                horizontalLineTo(3f)
                verticalLineToRelative(6.5f)
                horizontalLineToRelative(5.33f)
                close()
            }
        }.build()
        return _ViewModule!!
    }

@Suppress("ObjectPropertyName")
private var _ViewModule: ImageVector? = null
