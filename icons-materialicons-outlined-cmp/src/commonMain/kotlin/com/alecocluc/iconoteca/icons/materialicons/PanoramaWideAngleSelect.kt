package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.PanoramaWideAngleSelect: ImageVector
    get() {
        if (_PanoramaWideAngleSelect != null) {
            return _PanoramaWideAngleSelect!!
        }
        _PanoramaWideAngleSelect = ImageVector.Builder(
            name = "PanoramaWideAngleSelect",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 4f)
                curveToRelative(-3.97f, 0f, -6.85f, 0.63f, -9f, 1f)
                curveToRelative(-0.55f, 1.97f, -1f, 3.92f, -1f, 7f)
                curveToRelative(0f, 3.03f, 0.45f, 5.05f, 1f, 7f)
                curveToRelative(2.15f, 0.37f, 4.98f, 1f, 9f, 1f)
                curveToRelative(3.97f, 0f, 6.85f, -0.63f, 9f, -1f)
                curveToRelative(0.57f, -2.02f, 1f, -3.99f, 1f, -7f)
                curveToRelative(0f, -3.03f, -0.45f, -5.05f, -1f, -7f)
                curveToRelative(-2.15f, -0.37f, -4.98f, -1f, -9f, -1f)
                close()
            }
        }.build()
        return _PanoramaWideAngleSelect!!
    }

@Suppress("ObjectPropertyName")
private var _PanoramaWideAngleSelect: ImageVector? = null
