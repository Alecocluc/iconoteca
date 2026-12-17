package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.NotAccessible: ImageVector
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
                moveToRelative(10.49f, 0.49f)
                lineTo(3.51f, 3.51f)
                arcTo(0.996f, 0.996f, 0f, true, false, 2.1f, 4.92f)
                lineToRelative(7.9f, 7.9f)
                verticalLineTo(15f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(2.17f)
                lineToRelative(4.9f, 4.9f)
                curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0f)
                curveToRelative(0.4f, -0.39f, 0.4f, -1.02f, 0.01f, -1.41f)
                close()
                moveToRelative(-2.33f, -9.56f)
                arcToRelative(5.762f, 5.762f, 0f, false, true, -3.23f, -1.76f)
                lineToRelative(-1.29f, -1.43f)
                curveToRelative(-0.24f, -0.24f, -0.44f, -0.36f, -0.63f, -0.46f)
                curveToRelative(-0.36f, -0.19f, -0.72f, -0.3f, -1.2f, -0.26f)
                curveToRelative(-0.49f, 0.04f, -0.91f, 0.27f, -1.23f, 0.61f)
                lineTo(14f, 11.05f)
                curveToRelative(1f, 0.83f, 2.4f, 1.54f, 3.8f, 1.82f)
                curveToRelative(0.62f, 0.13f, 1.2f, -0.34f, 1.2f, -0.97f)
                curveToRelative(0f, -0.48f, -0.36f, -0.89f, -0.84f, -0.97f)
                close()
            }
        }.build()
        return _NotAccessible!!
    }

@Suppress("ObjectPropertyName")
private var _NotAccessible: ImageVector? = null
