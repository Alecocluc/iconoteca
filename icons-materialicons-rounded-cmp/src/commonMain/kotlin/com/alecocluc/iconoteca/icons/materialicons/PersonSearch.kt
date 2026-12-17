package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.PersonSearch: ImageVector
    get() {
        if (_PersonSearch != null) {
            return _PersonSearch!!
        }
        _PersonSearch = ImageVector.Builder(
            name = "PersonSearch",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 8f)
                arcToRelative(4f, 4f, 0f, true, false, 8f, 0f)
                arcToRelative(4f, 4f, 0f, true, false, -8f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.35f, 14.01f)
                curveTo(7.62f, 13.91f, 2f, 15.27f, 2f, 18f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(8.54f)
                curveToRelative(-2.47f, -2.76f, -1.23f, -5.89f, -1.19f, -5.99f)
                close()
                moveToRelative(9.08f, 4.01f)
                curveToRelative(0.47f, -0.8f, 0.7f, -1.77f, 0.48f, -2.82f)
                curveToRelative(-0.34f, -1.64f, -1.72f, -2.95f, -3.38f, -3.16f)
                curveToRelative(-2.63f, -0.34f, -4.85f, 1.87f, -4.5f, 4.5f)
                curveToRelative(0.22f, 1.66f, 1.52f, 3.04f, 3.16f, 3.38f)
                curveToRelative(1.05f, 0.22f, 2.02f, -0.01f, 2.82f, -0.48f)
                lineToRelative(1.86f, 1.86f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, -1.41f)
                lineToRelative(-1.85f, -1.87f)
                close()
                moveTo(16f, 18f)
                curveToRelative(-1.1f, 0f, -2f, -0.9f, -2f, -2f)
                reflectiveCurveToRelative(0.9f, -2f, 2f, -2f)
                reflectiveCurveToRelative(2f, 0.9f, 2f, 2f)
                reflectiveCurveToRelative(-0.9f, 2f, -2f, 2f)
                close()
            }
        }.build()
        return _PersonSearch!!
    }

@Suppress("ObjectPropertyName")
private var _PersonSearch: ImageVector? = null
