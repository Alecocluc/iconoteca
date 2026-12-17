package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.Preview: ImageVector
    get() {
        if (_Preview != null) {
            return _Preview!!
        }
        _Preview = ImageVector.Builder(
            name = "Preview",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 3f)
                verticalLineToRelative(18f)
                horizontalLineToRelative(18f)
                verticalLineTo(3f)
                horizontalLineTo(3f)
                close()
                moveToRelative(16f, 16f)
                horizontalLineTo(5f)
                verticalLineTo(7f)
                horizontalLineToRelative(14f)
                verticalLineToRelative(12f)
                close()
                moveToRelative(-5.5f, -6f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                reflectiveCurveToRelative(-1.5f, -0.67f, -1.5f, -1.5f)
                reflectiveCurveToRelative(0.67f, -1.5f, 1.5f, -1.5f)
                reflectiveCurveToRelative(1.5f, 0.67f, 1.5f, 1.5f)
                close()
                moveTo(12f, 9f)
                curveToRelative(-2.73f, 0f, -5.06f, 1.66f, -6f, 4f)
                curveToRelative(0.94f, 2.34f, 3.27f, 4f, 6f, 4f)
                reflectiveCurveToRelative(5.06f, -1.66f, 6f, -4f)
                curveToRelative(-0.94f, -2.34f, -3.27f, -4f, -6f, -4f)
                close()
                moveToRelative(0f, 6.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, -5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, 5f)
                close()
            }
        }.build()
        return _Preview!!
    }

@Suppress("ObjectPropertyName")
private var _Preview: ImageVector? = null
