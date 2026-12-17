package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.Css: ImageVector
    get() {
        if (_Css != null) {
            return _Css!!
        }
        _Css = ImageVector.Builder(
            name = "Css",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.5f, 15f)
                verticalLineToRelative(-2f)
                horizontalLineTo(11f)
                verticalLineToRelative(0.5f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-1f)
                horizontalLineTo(9.5f)
                verticalLineTo(9f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(2f)
                horizontalLineTo(13f)
                verticalLineToRelative(-0.5f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(3.5f)
                verticalLineTo(15f)
                horizontalLineToRelative(-5f)
                close()
                moveToRelative(6.5f, 0f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(-3.5f)
                horizontalLineToRelative(-3.5f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(0.5f)
                horizontalLineTo(21f)
                verticalLineTo(9f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(3.5f)
                horizontalLineToRelative(3.5f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-2f)
                verticalLineTo(13f)
                horizontalLineTo(16f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(-8f, -4f)
                verticalLineTo(9f)
                horizontalLineTo(3f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(-2f)
                horizontalLineTo(6.5f)
                verticalLineToRelative(0.5f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(0.5f)
                horizontalLineTo(8f)
                close()
            }
        }.build()
        return _Css!!
    }

@Suppress("ObjectPropertyName")
private var _Css: ImageVector? = null
