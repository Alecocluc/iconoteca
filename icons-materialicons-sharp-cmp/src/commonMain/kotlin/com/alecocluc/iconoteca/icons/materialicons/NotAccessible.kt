package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.NotAccessible: ImageVector
    get() {
        if (_NotAccessible != null) {
            return _NotAccessible!!
        }
        _NotAccessible = ImageVector.Builder(
            name = "NotAccessible",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                curveToRelative(1.1f, 0f, 2f, 0.9f, 2f, 2f)
                reflectiveCurveToRelative(-0.9f, 2f, -2f, 2f)
                reflectiveCurveToRelative(-2f, -0.9f, -2f, -2f)
                reflectiveCurveToRelative(0.9f, -2f, 2f, -2f)
                close()
                moveToRelative(-2f, 18f)
                curveToRelative(-1.66f, 0f, -3f, -1.34f, -3f, -3f)
                curveToRelative(0f, -1.31f, 0.84f, -2.41f, 2f, -2.83f)
                verticalLineTo(12.1f)
                arcToRelative(5f, 5f, 0f, true, false, 5.9f, 5.9f)
                horizontalLineToRelative(-2.07f)
                curveToRelative(-0.41f, 1.16f, -1.52f, 2f, -2.83f, 2f)
                close()
                moveToRelative(11.19f, 1.19f)
                lineTo(2.81f, 2.81f)
                lineTo(1.39f, 4.22f)
                lineTo(10f, 12.83f)
                verticalLineTo(17f)
                horizontalLineToRelative(4.17f)
                lineToRelative(5.61f, 5.61f)
                lineToRelative(1.41f, -1.42f)
                close()
                moveTo(19f, 11f)
                curveToRelative(-1.54f, 0.02f, -3.09f, -0.75f, -4.07f, -1.83f)
                lineToRelative(-1.29f, -1.43f)
                curveToRelative(-0.24f, -0.24f, -0.44f, -0.36f, -0.63f, -0.46f)
                curveToRelative(-0.36f, -0.19f, -0.72f, -0.3f, -1.2f, -0.26f)
                curveToRelative(-0.49f, 0.04f, -0.91f, 0.27f, -1.23f, 0.61f)
                lineTo(14f, 11.05f)
                curveToRelative(1.29f, 1.07f, 3.25f, 1.94f, 5f, 1.95f)
                verticalLineToRelative(-2f)
                close()
            }
        }.build()
        return _NotAccessible!!
    }

@Suppress("ObjectPropertyName")
private var _NotAccessible: ImageVector? = null
