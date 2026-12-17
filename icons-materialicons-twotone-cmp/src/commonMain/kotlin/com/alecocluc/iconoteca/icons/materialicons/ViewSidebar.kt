package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.ViewSidebar: ImageVector
    get() {
        if (_ViewSidebar != null) {
            return _ViewSidebar!!
        }
        _ViewSidebar = ImageVector.Builder(
            name = "ViewSidebar",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(20f, 8.67f)
                horizontalLineToRelative(-2.5f)
                verticalLineTo(6f)
                horizontalLineTo(20f)
                verticalLineToRelative(2.67f)
                close()
                moveToRelative(-2.5f, 2f)
                horizontalLineTo(20f)
                verticalLineToRelative(2.67f)
                horizontalLineToRelative(-2.5f)
                verticalLineToRelative(-2.67f)
                close()
                moveTo(4f, 6f)
                horizontalLineToRelative(11.5f)
                verticalLineToRelative(12f)
                horizontalLineTo(4f)
                verticalLineTo(6f)
                close()
                moveToRelative(13.5f, 12f)
                verticalLineToRelative(-2.67f)
                horizontalLineTo(20f)
                verticalLineTo(18f)
                horizontalLineToRelative(-2.5f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 4f)
                verticalLineToRelative(16f)
                horizontalLineToRelative(20f)
                verticalLineTo(4f)
                horizontalLineTo(2f)
                close()
                moveToRelative(18f, 4.67f)
                horizontalLineToRelative(-2.5f)
                verticalLineTo(6f)
                horizontalLineTo(20f)
                verticalLineToRelative(2.67f)
                close()
                moveToRelative(-2.5f, 2f)
                horizontalLineTo(20f)
                verticalLineToRelative(2.67f)
                horizontalLineToRelative(-2.5f)
                verticalLineToRelative(-2.67f)
                close()
                moveTo(4f, 6f)
                horizontalLineToRelative(11.5f)
                verticalLineToRelative(12f)
                horizontalLineTo(4f)
                verticalLineTo(6f)
                close()
                moveToRelative(13.5f, 12f)
                verticalLineToRelative(-2.67f)
                horizontalLineTo(20f)
                verticalLineTo(18f)
                horizontalLineToRelative(-2.5f)
                close()
            }
        }.build()
        return _ViewSidebar!!
    }

@Suppress("ObjectPropertyName")
private var _ViewSidebar: ImageVector? = null
