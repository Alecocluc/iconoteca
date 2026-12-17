package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.FeaturedPlayList: ImageVector
    get() {
        if (_FeaturedPlayList != null) {
            return _FeaturedPlayList!!
        }
        _FeaturedPlayList = ImageVector.Builder(
            name = "FeaturedPlayList",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 3f)
                horizontalLineTo(3f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(14f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(18f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(5f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(-9f, 8f)
                horizontalLineTo(3f)
                verticalLineTo(9f)
                horizontalLineToRelative(9f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(0f, -4f)
                horizontalLineTo(3f)
                verticalLineTo(5f)
                horizontalLineToRelative(9f)
                verticalLineToRelative(2f)
                close()
            }
        }.build()
        return _FeaturedPlayList!!
    }

@Suppress("ObjectPropertyName")
private var _FeaturedPlayList: ImageVector? = null
