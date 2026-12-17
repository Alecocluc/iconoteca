package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Brightness3: ImageVector
    get() {
        if (_Brightness3 != null) {
            return _Brightness3!!
        }
        _Brightness3 = ImageVector.Builder(
            name = "Brightness3",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.93f, 2f)
                horizontalLineToRelative(-0.14f)
                curveToRelative(-0.83f, 0.02f, -1.09f, 1.12f, -0.39f, 1.56f)
                arcTo(9.994f, 9.994f, 0f, false, true, 13.03f, 12f)
                curveToRelative(0f, 3.55f, -1.84f, 6.66f, -4.62f, 8.43f)
                curveToRelative(-0.71f, 0.46f, -0.43f, 1.55f, 0.41f, 1.57f)
                horizontalLineToRelative(0.21f)
                curveToRelative(6.05f, 0f, 10.86f, -5.39f, 9.87f, -11.63f)
                curveToRelative(-0.76f, -4.84f, -5.07f, -8.42f, -9.97f, -8.37f)
                close()
            }
        }.build()
        return _Brightness3!!
    }

@Suppress("ObjectPropertyName")
private var _Brightness3: ImageVector? = null
