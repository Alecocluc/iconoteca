package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Brightness2: ImageVector
    get() {
        if (_Brightness2 != null) {
            return _Brightness2!!
        }
        _Brightness2 = ImageVector.Builder(
            name = "Brightness2",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.43f, 2.3f)
                arcToRelative(9.917f, 9.917f, 0f, false, false, -6.63f, 0.64f)
                curveToRelative(-0.35f, 0.16f, -0.41f, 0.64f, -0.1f, 0.86f)
                curveTo(8.3f, 5.6f, 10f, 8.6f, 10f, 12f)
                curveToRelative(0f, 3.4f, -1.7f, 6.4f, -4.3f, 8.2f)
                curveToRelative(-0.32f, 0.22f, -0.26f, 0.7f, 0.09f, 0.86f)
                curveToRelative(1.28f, 0.6f, 2.71f, 0.94f, 4.21f, 0.94f)
                curveToRelative(6.05f, 0f, 10.85f, -5.38f, 9.87f, -11.6f)
                curveToRelative(-0.61f, -3.92f, -3.59f, -7.16f, -7.44f, -8.1f)
                close()
            }
        }.build()
        return _Brightness2!!
    }

@Suppress("ObjectPropertyName")
private var _Brightness2: ImageVector? = null
