package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.HighlightOff: ImageVector
    get() {
        if (_HighlightOff != null) {
            return _HighlightOff!!
        }
        _HighlightOff = ImageVector.Builder(
            name = "HighlightOff",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.89f, 8.7f)
                lineTo(12f, 10.59f)
                lineTo(10.11f, 8.7f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, -1.41f, 1.41f)
                lineTo(10.59f, 12f)
                lineTo(8.7f, 13.89f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, 1.41f)
                lineTo(12f, 13.41f)
                lineToRelative(1.89f, 1.89f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, -1.41f)
                lineTo(13.41f, 12f)
                lineToRelative(1.89f, -1.89f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, -1.41f)
                curveToRelative(-0.39f, -0.38f, -1.03f, -0.38f, -1.41f, 0f)
                close()
                moveTo(12f, 2f)
                curveTo(6.47f, 2f, 2f, 6.47f, 2f, 12f)
                reflectiveCurveToRelative(4.47f, 10f, 10f, 10f)
                reflectiveCurveToRelative(10f, -4.47f, 10f, -10f)
                reflectiveCurveTo(17.53f, 2f, 12f, 2f)
                close()
                moveToRelative(0f, 18f)
                curveToRelative(-4.41f, 0f, -8f, -3.59f, -8f, -8f)
                reflectiveCurveToRelative(3.59f, -8f, 8f, -8f)
                reflectiveCurveToRelative(8f, 3.59f, 8f, 8f)
                reflectiveCurveToRelative(-3.59f, 8f, -8f, 8f)
                close()
            }
        }.build()
        return _HighlightOff!!
    }

@Suppress("ObjectPropertyName")
private var _HighlightOff: ImageVector? = null
