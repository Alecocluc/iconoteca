package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.FilterAlt: ImageVector
    get() {
        if (_FilterAlt != null) {
            return _FilterAlt!!
        }
        _FilterAlt = ImageVector.Builder(
            name = "FilterAlt",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 6f)
                horizontalLineToRelative(10f)
                lineToRelative(-5.01f, 6.3f)
                lineTo(7f, 6f)
                close()
                moveToRelative(-2.75f, -0.39f)
                curveTo(6.27f, 8.2f, 10f, 13f, 10f, 13f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(2f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-6f)
                reflectiveCurveToRelative(3.72f, -4.8f, 5.74f, -7.39f)
                arcTo(0.998f, 0.998f, 0f, false, false, 18.95f, 4f)
                horizontalLineTo(5.04f)
                curveToRelative(-0.83f, 0f, -1.3f, 0.95f, -0.79f, 1.61f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(7f, 6f)
                horizontalLineToRelative(10f)
                lineToRelative(-5.01f, 6.3f)
                close()
            }
        }.build()
        return _FilterAlt!!
    }

@Suppress("ObjectPropertyName")
private var _FilterAlt: ImageVector? = null
