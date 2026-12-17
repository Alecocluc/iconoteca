package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.ViewModule: ImageVector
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
                fillAlpha = 0.3f,
            ) {
                moveTo(19f, 11f)
                horizontalLineToRelative(-3.33f)
                verticalLineTo(7f)
                horizontalLineTo(19f)
                verticalLineToRelative(4f)
                close()
                moveToRelative(-5.33f, 0f)
                horizontalLineToRelative(-3.33f)
                verticalLineTo(7f)
                horizontalLineToRelative(3.33f)
                verticalLineToRelative(4f)
                close()
                moveTo(8.33f, 7f)
                verticalLineToRelative(4f)
                horizontalLineTo(5f)
                verticalLineTo(7f)
                horizontalLineToRelative(3.33f)
                close()
                moveTo(5f, 17f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(3.33f)
                verticalLineToRelative(4f)
                horizontalLineTo(5f)
                close()
                moveToRelative(5.33f, 0f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(3.33f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(-3.33f)
                close()
                moveToRelative(5.34f, 0f)
                verticalLineToRelative(-4f)
                horizontalLineTo(19f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(-3.33f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 5f)
                verticalLineToRelative(14f)
                horizontalLineToRelative(18f)
                verticalLineTo(5f)
                horizontalLineTo(3f)
                close()
                moveToRelative(16f, 6f)
                horizontalLineToRelative(-3.33f)
                verticalLineTo(7f)
                horizontalLineTo(19f)
                verticalLineToRelative(4f)
                close()
                moveToRelative(-5.33f, 0f)
                horizontalLineToRelative(-3.33f)
                verticalLineTo(7f)
                horizontalLineToRelative(3.33f)
                verticalLineToRelative(4f)
                close()
                moveTo(8.33f, 7f)
                verticalLineToRelative(4f)
                horizontalLineTo(5f)
                verticalLineTo(7f)
                horizontalLineToRelative(3.33f)
                close()
                moveTo(5f, 17f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(3.33f)
                verticalLineToRelative(4f)
                horizontalLineTo(5f)
                close()
                moveToRelative(5.33f, 0f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(3.33f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(-3.33f)
                close()
                moveToRelative(5.34f, 0f)
                verticalLineToRelative(-4f)
                horizontalLineTo(19f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(-3.33f)
                close()
            }
        }.build()
        return _ViewModule!!
    }

@Suppress("ObjectPropertyName")
private var _ViewModule: ImageVector? = null
