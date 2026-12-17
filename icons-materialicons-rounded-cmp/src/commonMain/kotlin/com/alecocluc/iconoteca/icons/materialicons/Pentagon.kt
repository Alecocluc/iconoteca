package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Pentagon: ImageVector
    get() {
        if (_Pentagon != null) {
            return _Pentagon!!
        }
        _Pentagon = ImageVector.Builder(
            name = "Pentagon",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(2.47f, 10.42f)
                lineToRelative(3.07f, 9.22f)
                curveToRelative(0.28f, 0.81f, 1.04f, 1.36f, 1.9f, 1.36f)
                horizontalLineToRelative(9.12f)
                arcToRelative(2f, 2f, 0f, false, false, 1.9f, -1.37f)
                lineToRelative(3.07f, -9.22f)
                curveToRelative(0.28f, -0.84f, -0.03f, -1.76f, -0.75f, -2.27f)
                lineTo(13.15f, 2.8f)
                arcToRelative(2f, 2f, 0f, false, false, -2.29f, 0f)
                lineTo(3.22f, 8.14f)
                curveToRelative(-0.72f, 0.51f, -1.03f, 1.44f, -0.75f, 2.28f)
                close()
            }
        }.build()
        return _Pentagon!!
    }

@Suppress("ObjectPropertyName")
private var _Pentagon: ImageVector? = null
