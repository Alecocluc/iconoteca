package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.Audiotrack: ImageVector
    get() {
        if (_Audiotrack != null) {
            return _Audiotrack!!
        }
        _Audiotrack = ImageVector.Builder(
            name = "Audiotrack",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 3f)
                verticalLineToRelative(9.28f)
                arcToRelative(4.39f, 4.39f, 0f, false, false, -1.5f, -0.28f)
                curveTo(8.01f, 12f, 6f, 14.01f, 6f, 16.5f)
                reflectiveCurveTo(8.01f, 21f, 10.5f, 21f)
                curveToRelative(2.31f, 0f, 4.2f, -1.75f, 4.45f, -4f)
                horizontalLineTo(15f)
                verticalLineTo(6f)
                horizontalLineToRelative(4f)
                verticalLineTo(3f)
                horizontalLineToRelative(-7f)
                close()
            }
        }.build()
        return _Audiotrack!!
    }

@Suppress("ObjectPropertyName")
private var _Audiotrack: ImageVector? = null
