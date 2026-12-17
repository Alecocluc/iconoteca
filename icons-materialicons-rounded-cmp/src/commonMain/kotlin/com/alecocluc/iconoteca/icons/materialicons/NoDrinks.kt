package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.NoDrinks: ImageVector
    get() {
        if (_NoDrinks != null) {
            return _NoDrinks!!
        }
        _NoDrinks = ImageVector.Builder(
            name = "NoDrinks",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.49f, 20.49f)
                lineTo(3.51f, 3.51f)
                arcTo(0.996f, 0.996f, 0f, true, false, 2.1f, 4.92f)
                lineToRelative(7.54f, 7.54f)
                lineTo(11f, 14f)
                verticalLineToRelative(5f)
                horizontalLineTo(7f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                reflectiveCurveToRelative(0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(10f)
                curveToRelative(0.32f, 0f, 0.59f, -0.16f, 0.78f, -0.4f)
                lineToRelative(1.3f, 1.3f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, -1.41f)
                close()
                moveTo(13f, 19f)
                verticalLineToRelative(-3.17f)
                lineTo(16.17f, 19f)
                horizontalLineTo(13f)
                close()
                moveTo(7.83f, 5f)
                lineToRelative(-2f, -2f)
                horizontalLineToRelative(13.72f)
                curveToRelative(0.8f, 0f, 1.45f, 0.65f, 1.45f, 1.45f)
                curveToRelative(0f, 0.35f, -0.13f, 0.7f, -0.37f, 0.96f)
                lineToRelative(-5.83f, 6.56f)
                lineTo(9.83f, 7f)
                horizontalLineToRelative(6.74f)
                lineToRelative(1.78f, -2f)
                horizontalLineTo(7.83f)
                close()
            }
        }.build()
        return _NoDrinks!!
    }

@Suppress("ObjectPropertyName")
private var _NoDrinks: ImageVector? = null
