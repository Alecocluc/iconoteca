package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.WrongLocation: ImageVector
    get() {
        if (_WrongLocation != null) {
            return _WrongLocation!!
        }
        _WrongLocation = ImageVector.Builder(
            name = "WrongLocation",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 10f)
                verticalLineTo(3.26f)
                curveToRelative(-0.65f, -0.17f, -1.32f, -0.26f, -2f, -0.26f)
                curveToRelative(-4.2f, 0f, -8f, 3.22f, -8f, 8.2f)
                curveToRelative(0f, 3.32f, 2.67f, 7.25f, 8f, 11.8f)
                curveToRelative(5.33f, -4.55f, 8f, -8.48f, 8f, -11.8f)
                curveToRelative(0f, -0.41f, -0.04f, -0.81f, -0.09f, -1.2f)
                horizontalLineTo(14f)
                close()
                moveToRelative(-2f, 3f)
                curveToRelative(-1.1f, 0f, -2f, -0.9f, -2f, -2f)
                reflectiveCurveToRelative(0.9f, -2f, 2f, -2f)
                reflectiveCurveToRelative(2f, 0.9f, 2f, 2f)
                reflectiveCurveToRelative(-0.9f, 2f, -2f, 2f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(22.54f, 2.88f)
                lineToRelative(-1.42f, -1.42f)
                lineTo(19f, 3.59f)
                lineToRelative(-2.12f, -2.13f)
                lineToRelative(-1.42f, 1.42f)
                lineTo(17.59f, 5f)
                lineToRelative(-2.13f, 2.12f)
                lineToRelative(1.42f, 1.42f)
                lineTo(19f, 6.41f)
                lineToRelative(2.12f, 2.13f)
                lineToRelative(1.42f, -1.42f)
                lineTo(20.41f, 5f)
                close()
            }
        }.build()
        return _WrongLocation!!
    }

@Suppress("ObjectPropertyName")
private var _WrongLocation: ImageVector? = null
