package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Icecream: ImageVector
    get() {
        if (_Icecream != null) {
            return _Icecream!!
        }
        _Icecream = ImageVector.Builder(
            name = "Icecream",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.38f, 6.24f)
                curveTo(17.79f, 3.24f, 15.14f, 1f, 12f, 1f)
                reflectiveCurveTo(6.21f, 3.24f, 5.62f, 6.24f)
                arcTo(4.014f, 4.014f, 0f, false, false, 3f, 10f)
                curveToRelative(0f, 2.21f, 1.79f, 4f, 4f, 4f)
                curveToRelative(0.12f, 0f, 0.23f, -0.02f, 0.34f, -0.02f)
                lineToRelative(3.83f, 7.31f)
                curveToRelative(0.38f, 0.72f, 1.41f, 0.71f, 1.78f, -0.01f)
                lineToRelative(3.73f, -7.31f)
                curveToRelative(0.11f, 0.01f, 0.21f, 0.03f, 0.32f, 0.03f)
                curveToRelative(2.21f, 0f, 4f, -1.79f, 4f, -4f)
                curveToRelative(0f, -1.71f, -1.08f, -3.19f, -2.62f, -3.76f)
                close()
                moveToRelative(-6.33f, 12.39f)
                lineToRelative(-2.73f, -5.21f)
                arcToRelative(6.468f, 6.468f, 0f, false, false, 5.4f, -0.02f)
                lineToRelative(-2.67f, 5.23f)
                close()
            }
        }.build()
        return _Icecream!!
    }

@Suppress("ObjectPropertyName")
private var _Icecream: ImageVector? = null
