package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.FeaturedVideo: ImageVector
    get() {
        if (_FeaturedVideo != null) {
            return _FeaturedVideo!!
        }
        _FeaturedVideo = ImageVector.Builder(
            name = "FeaturedVideo",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23f, 3f)
                horizontalLineTo(1f)
                verticalLineToRelative(18f)
                horizontalLineToRelative(22f)
                verticalLineTo(3f)
                close()
                moveToRelative(-11f, 9f)
                horizontalLineTo(3f)
                verticalLineTo(5f)
                horizontalLineToRelative(9f)
                verticalLineToRelative(7f)
                close()
            }
        }.build()
        return _FeaturedVideo!!
    }

@Suppress("ObjectPropertyName")
private var _FeaturedVideo: ImageVector? = null
