package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.TrendingFlat: ImageVector
    get() {
        if (_TrendingFlat != null) {
            return _TrendingFlat!!
        }
        _TrendingFlat = ImageVector.Builder(
            name = "TrendingFlat",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(22f, 12f)
                lineToRelative(-4f, -4f)
                verticalLineToRelative(3f)
                horizontalLineTo(3f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(15f)
                verticalLineToRelative(3f)
                lineToRelative(4f, -4f)
                close()
            }
        }.build()
        return _TrendingFlat!!
    }

@Suppress("ObjectPropertyName")
private var _TrendingFlat: ImageVector? = null
