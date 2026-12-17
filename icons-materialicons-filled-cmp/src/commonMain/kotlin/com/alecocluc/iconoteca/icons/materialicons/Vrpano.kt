package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.Vrpano: ImageVector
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
                moveTo(12f, 15f)
                curveToRelative(-2.34f, 0f, -4.52f, 0.15f, -6.52f, 0.41f)
                lineToRelative(3.69f, -4.42f)
                lineToRelative(2f, 2.4f)
                lineTo(14f, 10f)
                lineToRelative(4.51f, 5.4f)
                curveToRelative(-1.99f, -0.25f, -4.21f, -0.4f, -6.51f, -0.4f)
                close()
            }
        }.build()
        return _Vrpano!!
    }

@Suppress("ObjectPropertyName")
private var _Vrpano: ImageVector? = null
