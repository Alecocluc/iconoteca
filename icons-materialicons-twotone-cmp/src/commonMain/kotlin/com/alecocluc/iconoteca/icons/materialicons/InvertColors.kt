package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.InvertColors: ImageVector
    get() {
        if (_InvertColors != null) {
            return _InvertColors!!
        }
        _InvertColors = ImageVector.Builder(
            name = "InvertColors",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(7.75f, 8.99f)
                arcTo(5.766f, 5.766f, 0f, false, false, 6f, 13.13f)
                curveTo(6f, 16.37f, 8.69f, 19f, 12f, 19f)
                verticalLineTo(4.81f)
                lineTo(7.75f, 8.99f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.65f, 7.56f)
                lineTo(12f, 2f)
                lineTo(6.35f, 7.56f)
                curveTo(4.9f, 8.99f, 4f, 10.96f, 4f, 13.13f)
                curveTo(4f, 17.48f, 7.58f, 21f, 12f, 21f)
                reflectiveCurveToRelative(8f, -3.52f, 8f, -7.87f)
                curveToRelative(0f, -2.17f, -0.9f, -4.14f, -2.35f, -5.57f)
                close()
                moveTo(6f, 13.13f)
                curveToRelative(0f, -1.56f, 0.62f, -3.03f, 1.75f, -4.14f)
                lineTo(12f, 4.81f)
                verticalLineTo(19f)
                curveToRelative(-3.31f, 0f, -6f, -2.63f, -6f, -5.87f)
                close()
            }
        }.build()
        return _InvertColors!!
    }

@Suppress("ObjectPropertyName")
private var _InvertColors: ImageVector? = null
