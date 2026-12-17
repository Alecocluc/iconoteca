package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.ScubaDiving: ImageVector
    get() {
        if (_ScubaDiving != null) {
            return _ScubaDiving!!
        }
        _ScubaDiving = ImageVector.Builder(
            name = "ScubaDiving",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1f, 13f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                reflectiveCurveToRelative(2f, 0.9f, 2f, 2f)
                reflectiveCurveToRelative(-0.9f, 2f, -2f, 2f)
                reflectiveCurveToRelative(-2f, -0.9f, -2f, -2f)
                close()
                moveToRelative(7.89f, -2.89f)
                lineToRelative(3.56f, -0.95f)
                curveToRelative(0.53f, -0.14f, 0.85f, -0.69f, 0.71f, -1.22f)
                lineToRelative(-0.26f, -0.97f)
                curveToRelative(-0.14f, -0.53f, -0.69f, -0.85f, -1.22f, -0.71f)
                lineToRelative(-3.57f, 0.95f)
                curveToRelative(-0.8f, 0.21f, -1.28f, 1.04f, -1.06f, 1.84f)
                curveToRelative(0.22f, 0.8f, 1.04f, 1.28f, 1.84f, 1.06f)
                close()
                moveToRelative(13.63f, -7.59f)
                arcToRelative(0.73f, 0.73f, 0f, false, false, -1.04f, 0f)
                lineTo(19f, 5f)
                lineToRelative(-2f, 4f)
                lineToRelative(-9.48f, 2.87f)
                curveToRelative(-0.82f, 0.2f, -1.39f, 0.89f, -1.5f, 1.68f)
                lineTo(5.24f, 18f)
                lineTo(3f, 21f)
                curveToRelative(-0.33f, 0.44f, -0.24f, 1.07f, 0.2f, 1.4f)
                curveToRelative(0.44f, 0.33f, 1.07f, 0.24f, 1.4f, -0.2f)
                lineTo(7f, 19f)
                lineToRelative(1.14f, -3.14f)
                lineToRelative(5.57f, -1.77f)
                curveToRelative(0.19f, -0.06f, 0.38f, -0.15f, 0.54f, -0.27f)
                lineToRelative(4.2f, -2.94f)
                curveToRelative(0.36f, -0.25f, 0.62f, -0.61f, 0.75f, -1.02f)
                lineToRelative(1.3f, -3.96f)
                lineToRelative(2.06f, -2.38f)
                curveToRelative(0.25f, -0.3f, 0.23f, -0.73f, -0.04f, -1f)
                close()
            }
        }.build()
        return _ScubaDiving!!
    }

@Suppress("ObjectPropertyName")
private var _ScubaDiving: ImageVector? = null
