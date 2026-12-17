package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Contactless: ImageVector
    get() {
        if (_Contactless != null) {
            return _Contactless!!
        }
        _Contactless = ImageVector.Builder(
            name = "Contactless",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                curveTo(6.48f, 2f, 2f, 6.48f, 2f, 12f)
                reflectiveCurveToRelative(4.48f, 10f, 10f, 10f)
                reflectiveCurveToRelative(10f, -4.48f, 10f, -10f)
                reflectiveCurveTo(17.52f, 2f, 12f, 2f)
                close()
                moveTo(8.75f, 13.68f)
                curveToRelative(-0.13f, 0.43f, -0.62f, 0.63f, -1.02f, 0.45f)
                arcToRelative(0.749f, 0.749f, 0f, false, true, -0.4f, -0.9f)
                curveToRelative(0.12f, -0.41f, 0.18f, -0.83f, 0.17f, -1.24f)
                curveToRelative(-0.01f, -0.41f, -0.06f, -0.8f, -0.17f, -1.18f)
                curveToRelative(-0.1f, -0.36f, 0.06f, -0.75f, 0.4f, -0.9f)
                curveToRelative(0.42f, -0.19f, 0.91f, 0.04f, 1.04f, 0.49f)
                curveToRelative(0.15f, 0.51f, 0.22f, 1.03f, 0.23f, 1.57f)
                arcToRelative(6f, 6f, 0f, false, true, -0.25f, 1.71f)
                close()
                moveToRelative(3.14f, 1.59f)
                curveToRelative(-0.17f, 0.41f, -0.67f, 0.57f, -1.06f, 0.35f)
                arcToRelative(0.755f, 0.755f, 0f, false, true, -0.32f, -0.94f)
                curveToRelative(0.33f, -0.77f, 0.49f, -1.63f, 0.49f, -2.56f)
                curveToRelative(0f, -0.96f, -0.18f, -1.89f, -0.53f, -2.78f)
                curveToRelative(-0.14f, -0.36f, 0.02f, -0.76f, 0.36f, -0.94f)
                curveToRelative(0.39f, -0.2f, 0.87f, -0.02f, 1.03f, 0.39f)
                curveToRelative(0.42f, 1.06f, 0.63f, 2.18f, 0.63f, 3.33f)
                curveToRelative(0.02f, 1.13f, -0.19f, 2.19f, -0.6f, 3.15f)
                close()
                moveTo(15f, 16.6f)
                arcToRelative(0.748f, 0.748f, 0f, false, true, -1.39f, -0.56f)
                curveToRelative(0.59f, -1.39f, 0.89f, -2.75f, 0.89f, -4.06f)
                curveToRelative(0f, -1.31f, -0.3f, -2.65f, -0.88f, -4.01f)
                curveToRelative(-0.16f, -0.36f, 0.01f, -0.78f, 0.36f, -0.95f)
                curveToRelative(0.39f, -0.2f, 0.85f, -0.02f, 1.02f, 0.38f)
                curveToRelative(0.66f, 1.54f, 1f, 3.08f, 1f, 4.58f)
                reflectiveCurveToRelative(-0.34f, 3.06f, -1f, 4.62f)
                close()
            }
        }.build()
        return _Contactless!!
    }

@Suppress("ObjectPropertyName")
private var _Contactless: ImageVector? = null
