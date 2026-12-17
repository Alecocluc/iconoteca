package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Elasticstack: ImageVector
    get() {
        if (_Elasticstack != null) {
            return _Elasticstack!!
        }
        _Elasticstack = ImageVector.Builder(
            name = "Elasticstack",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.875f, 0f)
                curveTo(0.839f, 0f, 0f, 0.84f, 0f, 1.875f)
                verticalLineToRelative(4.792f)
                horizontalLineToRelative(24f)
                verticalLineTo(1.875f)
                curveTo(24f, 0.839f, 23.16f, 0f, 22.125f, 0f)
                close()
                moveTo(0f, 8.889f)
                verticalLineToRelative(6.222f)
                horizontalLineToRelative(24f)
                verticalLineTo(8.89f)
                close()
                moveToRelative(0f, 8.444f)
                verticalLineToRelative(4.792f)
                curveTo(0f, 23.161f, 0.84f, 24f, 1.875f, 24f)
                horizontalLineToRelative(9f)
                verticalLineToRelative(-6.667f)
                close()
                moveToRelative(13.125f, 0f)
                verticalLineTo(24f)
                horizontalLineToRelative(9f)
                curveTo(23.161f, 24f, 24f, 23.16f, 24f, 22.125f)
                verticalLineToRelative(-4.792f)
                close()
            }
        }.build()
        return _Elasticstack!!
    }

@Suppress("ObjectPropertyName")
private var _Elasticstack: ImageVector? = null
