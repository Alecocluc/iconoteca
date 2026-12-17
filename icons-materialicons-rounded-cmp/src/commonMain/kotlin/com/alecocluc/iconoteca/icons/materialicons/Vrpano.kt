package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Vrpano: ImageVector
    get() {
        if (_Vrpano != null) {
            return _Vrpano!!
        }
        _Vrpano = ImageVector.Builder(
            name = "Vrpano",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.69f, 4.05f)
                curveTo(18.66f, 4.73f, 15.86f, 5.5f, 12f, 5.5f)
                curveToRelative(-3.89f, 0f, -6.95f, -0.84f, -8.69f, -1.43f)
                arcTo(0.993f, 0.993f, 0f, false, false, 2f, 5.02f)
                verticalLineTo(19f)
                curveToRelative(0f, 0.68f, 0.66f, 1.17f, 1.31f, 0.95f)
                curveTo(5.36f, 19.26f, 8.1f, 18.5f, 12f, 18.5f)
                curveToRelative(3.87f, 0f, 6.66f, 0.76f, 8.69f, 1.45f)
                arcTo(0.999f, 0.999f, 0f, false, false, 22f, 19f)
                verticalLineTo(5f)
                curveToRelative(0f, -0.68f, -0.66f, -1.16f, -1.31f, -0.95f)
                close()
                moveToRelative(-3.41f, 11.21f)
                arcTo(55.23f, 55.23f, 0f, false, false, 12f, 15f)
                curveToRelative(-1.87f, 0f, -3.63f, 0.1f, -5.28f, 0.27f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.43f, -0.82f)
                lineToRelative(2.5f, -3f)
                curveToRelative(0.2f, -0.24f, 0.57f, -0.24f, 0.77f, 0f)
                lineToRelative(1.62f, 1.94f)
                lineToRelative(2.44f, -2.93f)
                curveToRelative(0.2f, -0.24f, 0.57f, -0.24f, 0.77f, 0f)
                lineToRelative(3.32f, 3.99f)
                curveToRelative(0.28f, 0.34f, 0.01f, 0.86f, -0.43f, 0.81f)
                close()
            }
        }.build()
        return _Vrpano!!
    }

@Suppress("ObjectPropertyName")
private var _Vrpano: ImageVector? = null
