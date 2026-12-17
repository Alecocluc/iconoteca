package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.FormatOverline: ImageVector
    get() {
        if (_FormatOverline != null) {
            return _FormatOverline!!
        }
        _FormatOverline = ImageVector.Builder(
            name = "FormatOverline",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 3f)
                verticalLineToRelative(2f)
                horizontalLineTo(5f)
                verticalLineTo(3f)
                horizontalLineToRelative(14f)
                close()
                moveToRelative(-7f, 4f)
                curveToRelative(-3.87f, 0f, -7f, 3.13f, -7f, 7f)
                reflectiveCurveToRelative(3.13f, 7f, 7f, 7f)
                reflectiveCurveToRelative(7f, -3.13f, 7f, -7f)
                reflectiveCurveToRelative(-3.13f, -7f, -7f, -7f)
                close()
                moveToRelative(0f, 11.5f)
                curveToRelative(-2.49f, 0f, -4.5f, -2.01f, -4.5f, -4.5f)
                reflectiveCurveTo(9.51f, 9.5f, 12f, 9.5f)
                reflectiveCurveToRelative(4.5f, 2.01f, 4.5f, 4.5f)
                reflectiveCurveToRelative(-2.01f, 4.5f, -4.5f, 4.5f)
                close()
            }
        }.build()
        return _FormatOverline!!
    }

@Suppress("ObjectPropertyName")
private var _FormatOverline: ImageVector? = null
