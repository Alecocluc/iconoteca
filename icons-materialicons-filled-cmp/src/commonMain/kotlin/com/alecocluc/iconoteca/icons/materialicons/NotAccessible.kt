package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.NotAccessible: ImageVector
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
                moveToRelative(14f, 11.05f)
                lineToRelative(-3.42f, -3.42f)
                curveToRelative(0.32f, -0.34f, 0.74f, -0.57f, 1.23f, -0.61f)
                curveToRelative(0.48f, -0.04f, 0.84f, 0.07f, 1.2f, 0.26f)
                curveToRelative(0.19f, 0.1f, 0.39f, 0.22f, 0.63f, 0.46f)
                lineToRelative(1.29f, 1.43f)
                curveToRelative(0.98f, 1.08f, 2.53f, 1.85f, 4.07f, 1.83f)
                verticalLineToRelative(2f)
                curveToRelative(-1.75f, -0.01f, -3.71f, -0.88f, -5f, -1.95f)
                close()
                moveTo(12f, 6f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                reflectiveCurveToRelative(-0.9f, -2f, -2f, -2f)
                reflectiveCurveToRelative(-2f, 0.9f, -2f, 2f)
                reflectiveCurveToRelative(0.9f, 2f, 2f, 2f)
                close()
                moveTo(2.81f, 2.81f)
                lineTo(1.39f, 4.22f)
                lineTo(10f, 12.83f)
                verticalLineTo(15f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(2.17f)
                lineToRelative(5.61f, 5.61f)
                lineToRelative(1.41f, -1.41f)
                lineTo(2.81f, 2.81f)
                close()
                moveTo(10f, 20f)
                curveToRelative(-1.66f, 0f, -3f, -1.34f, -3f, -3f)
                curveToRelative(0f, -1.31f, 0.84f, -2.41f, 2f, -2.83f)
                verticalLineTo(12.1f)
                arcToRelative(5f, 5f, 0f, true, false, 5.9f, 5.9f)
                horizontalLineToRelative(-2.07f)
                curveToRelative(-0.41f, 1.16f, -1.52f, 2f, -2.83f, 2f)
                close()
            }
        }.build()
        return _NotAccessible!!
    }

@Suppress("ObjectPropertyName")
private var _NotAccessible: ImageVector? = null
