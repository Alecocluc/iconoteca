package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Gite: ImageVector
    get() {
        if (_Gite != null) {
            return _Gite!!
        }
        _Gite = ImageVector.Builder(
            name = "Gite",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(21.41f, 9.41f)
                lineToRelative(-2.83f, -2.83f)
                curveToRelative(-0.37f, -0.37f, -0.88f, -0.58f, -1.41f, -0.58f)
                horizontalLineTo(9f)
                verticalLineTo(5f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                reflectiveCurveToRelative(-1f, 0.45f, -1f, 1f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-0.17f)
                curveToRelative(-0.53f, 0f, -1.04f, 0.21f, -1.42f, 0.59f)
                lineTo(2.59f, 9.41f)
                curveToRelative(-0.38f, 0.38f, -0.59f, 0.89f, -0.59f, 1.42f)
                verticalLineTo(17f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(16f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineToRelative(-6.17f)
                curveToRelative(0f, -0.53f, -0.21f, -1.04f, -0.59f, -1.42f)
                close()
                moveTo(14f, 17f)
                horizontalLineTo(4f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(5f)
                close()
                moveToRelative(6f, 0f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(-6.17f)
                lineToRelative(2f, -2f)
                lineToRelative(2f, 2f)
                verticalLineTo(17f)
                close()
            }
        }.build()
        return _Gite!!
    }

@Suppress("ObjectPropertyName")
private var _Gite: ImageVector? = null
