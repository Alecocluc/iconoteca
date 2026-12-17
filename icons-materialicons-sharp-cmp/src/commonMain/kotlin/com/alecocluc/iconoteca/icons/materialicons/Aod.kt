package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.Aod: ImageVector
    get() {
        if (_Aod != null) {
            return _Aod!!
        }
        _Aod = ImageVector.Builder(
            name = "Aod",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 1f)
                horizontalLineTo(5f)
                verticalLineToRelative(22f)
                horizontalLineToRelative(14f)
                verticalLineTo(1f)
                close()
                moveToRelative(-2f, 17f)
                horizontalLineTo(7f)
                verticalLineTo(6f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(12f)
                close()
                moveToRelative(-9f, -8f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(1.5f)
                horizontalLineTo(8f)
                verticalLineTo(10f)
                close()
                moveToRelative(1f, 3f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(1.5f)
                horizontalLineTo(9f)
                verticalLineTo(13f)
                close()
            }
        }.build()
        return _Aod!!
    }

@Suppress("ObjectPropertyName")
private var _Aod: ImageVector? = null
