package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.ViewComfy: ImageVector
    get() {
        if (_ViewComfy != null) {
            return _ViewComfy!!
        }
        _ViewComfy = ImageVector.Builder(
            name = "ViewComfy",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(10f, 18f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(-5f)
                horizontalLineTo(10f)
                verticalLineToRelative(5f)
                close()
                moveTo(4f, 6f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(16f)
                verticalLineTo(6f)
                horizontalLineTo(4f)
                close()
                moveToRelative(0f, 12f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-5f)
                horizontalLineTo(4f)
                verticalLineToRelative(5f)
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
                moveToRelative(6f, 14f)
                horizontalLineTo(4f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(5f)
                close()
                moveToRelative(12f, 0f)
                horizontalLineTo(10f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(5f)
                close()
                moveToRelative(0f, -7f)
                horizontalLineTo(4f)
                verticalLineTo(6f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(5f)
                close()
            }
        }.build()
        return _ViewComfy!!
    }

@Suppress("ObjectPropertyName")
private var _ViewComfy: ImageVector? = null
