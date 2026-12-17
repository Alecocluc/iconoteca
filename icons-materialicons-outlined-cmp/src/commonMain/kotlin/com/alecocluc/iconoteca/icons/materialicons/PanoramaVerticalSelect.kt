package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.PanoramaVerticalSelect: ImageVector
    get() {
        if (_PanoramaVerticalSelect != null) {
            return _PanoramaVerticalSelect!!
        }
        _PanoramaVerticalSelect = ImageVector.Builder(
            name = "PanoramaVerticalSelect",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.5f, 12f)
                curveToRelative(0f, -3.89f, 0.84f, -6.95f, 1.43f, -8.69f)
                arcTo(0.993f, 0.993f, 0f, false, false, 18.98f, 2f)
                horizontalLineTo(5f)
                curveToRelative(-0.68f, 0f, -1.16f, 0.66f, -0.95f, 1.31f)
                curveTo(4.74f, 5.36f, 5.5f, 8.1f, 5.5f, 12f)
                curveToRelative(0f, 3.87f, -0.76f, 6.66f, -1.45f, 8.69f)
                curveToRelative(-0.21f, 0.65f, 0.27f, 1.31f, 0.95f, 1.31f)
                horizontalLineToRelative(14f)
                curveToRelative(0.68f, 0f, 1.17f, -0.66f, 0.95f, -1.31f)
                curveToRelative(-0.68f, -2.03f, -1.45f, -4.83f, -1.45f, -8.69f)
                close()
            }
        }.build()
        return _PanoramaVerticalSelect!!
    }

@Suppress("ObjectPropertyName")
private var _PanoramaVerticalSelect: ImageVector? = null
