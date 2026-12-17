package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.FormatColorText: ImageVector
    get() {
        if (_FormatColorText != null) {
            return _FormatColorText!!
        }
        _FormatColorText = ImageVector.Builder(
            name = "FormatColorText",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 20f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                reflectiveCurveToRelative(0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(16f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                reflectiveCurveToRelative(-0.9f, -2f, -2f, -2f)
                close()
                moveTo(7.11f, 17f)
                curveToRelative(0.48f, 0f, 0.91f, -0.3f, 1.06f, -0.75f)
                lineToRelative(1.01f, -2.83f)
                horizontalLineToRelative(5.65f)
                lineToRelative(0.99f, 2.82f)
                curveToRelative(0.16f, 0.46f, 0.59f, 0.76f, 1.07f, 0.76f)
                curveToRelative(0.79f, 0f, 1.33f, -0.79f, 1.05f, -1.52f)
                lineTo(13.69f, 4.17f)
                curveTo(13.43f, 3.47f, 12.75f, 3f, 12f, 3f)
                reflectiveCurveToRelative(-1.43f, 0.47f, -1.69f, 1.17f)
                lineTo(6.06f, 15.48f)
                curveToRelative(-0.28f, 0.73f, 0.27f, 1.52f, 1.05f, 1.52f)
                close()
                moveToRelative(4.83f, -11.4f)
                horizontalLineToRelative(0.12f)
                lineToRelative(2.03f, 5.79f)
                horizontalLineTo(9.91f)
                lineToRelative(2.03f, -5.79f)
                close()
            }
        }.build()
        return _FormatColorText!!
    }

@Suppress("ObjectPropertyName")
private var _FormatColorText: ImageVector? = null
