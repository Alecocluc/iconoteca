package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Nature: ImageVector
    get() {
        if (_Nature != null) {
            return _Nature!!
        }
        _Nature = ImageVector.Builder(
            name = "Nature",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 16.12f)
                curveToRelative(3.37f, -0.4f, 6.01f, -3.19f, 6.16f, -6.64f)
                curveToRelative(0.17f, -3.87f, -3.02f, -7.25f, -6.89f, -7.31f)
                curveToRelative(-3.92f, -0.05f, -7.1f, 3.1f, -7.1f, 7f)
                arcTo(6.98f, 6.98f, 0f, false, false, 11f, 16.06f)
                verticalLineTo(20f)
                horizontalLineTo(6f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                reflectiveCurveToRelative(0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(12f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                reflectiveCurveToRelative(-0.45f, -1f, -1f, -1f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(-3.88f)
                close()
            }
        }.build()
        return _Nature!!
    }

@Suppress("ObjectPropertyName")
private var _Nature: ImageVector? = null
