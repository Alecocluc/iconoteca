package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Prosieben: ImageVector
    get() {
        if (_Prosieben != null) {
            return _Prosieben!!
        }
        _Prosieben = ImageVector.Builder(
            name = "Prosieben",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0.24f, 0f)
                horizontalLineTo(23.68f)
                verticalLineTo(6.64f)
                horizontalLineTo(0.24f)
                moveTo(23.76f, 7.92f)
                verticalLineTo(24f)
                horizontalLineTo(0.24f)
                reflectiveCurveToRelative(2.88f, -7.84f, 10.48f, -12.48f)
                curveToRelative(7.12f, -4.4f, 13.04f, -3.6f, 13.04f, -3.6f)
                close()
            }
        }.build()
        return _Prosieben!!
    }

@Suppress("ObjectPropertyName")
private var _Prosieben: ImageVector? = null
