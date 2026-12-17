package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.ArrowForwardIos: ImageVector
    get() {
        if (_ArrowForwardIos != null) {
            return _ArrowForwardIos!!
        }
        _ArrowForwardIos = ImageVector.Builder(
            name = "ArrowForwardIos",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.38f, 21.01f)
                curveToRelative(0.49f, 0.49f, 1.28f, 0.49f, 1.77f, 0f)
                lineToRelative(8.31f, -8.31f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, -1.41f)
                lineTo(9.15f, 2.98f)
                curveToRelative(-0.49f, -0.49f, -1.28f, -0.49f, -1.77f, 0f)
                reflectiveCurveToRelative(-0.49f, 1.28f, 0f, 1.77f)
                lineTo(14.62f, 12f)
                lineToRelative(-7.25f, 7.25f)
                curveToRelative(-0.48f, 0.48f, -0.48f, 1.28f, 0.01f, 1.76f)
                close()
            }
        }.build()
        return _ArrowForwardIos!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowForwardIos: ImageVector? = null
