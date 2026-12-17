package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.NotListedLocation: ImageVector
    get() {
        if (_NotListedLocation != null) {
            return _NotListedLocation!!
        }
        _NotListedLocation = ImageVector.Builder(
            name = "NotListedLocation",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                curveToRelative(-4.2f, 0f, -8f, 3.22f, -8f, 8.2f)
                curveToRelative(0f, 3.18f, 2.45f, 6.92f, 7.34f, 11.22f)
                curveToRelative(0.38f, 0.33f, 0.95f, 0.33f, 1.33f, 0f)
                curveTo(17.55f, 17.12f, 20f, 13.38f, 20f, 10.2f)
                curveTo(20f, 5.22f, 16.2f, 2f, 12f, 2f)
                close()
                moveToRelative(0.01f, 14f)
                curveToRelative(-0.59f, 0f, -1.05f, -0.47f, -1.05f, -1.05f)
                curveToRelative(0f, -0.59f, 0.47f, -1.04f, 1.05f, -1.04f)
                curveToRelative(0.59f, 0f, 1.04f, 0.45f, 1.04f, 1.04f)
                curveToRelative(0f, 0.58f, -0.44f, 1.05f, -1.04f, 1.05f)
                close()
                moveToRelative(2.51f, -6.17f)
                curveToRelative(-0.63f, 0.93f, -1.23f, 1.21f, -1.56f, 1.81f)
                curveToRelative(-0.08f, 0.14f, -0.13f, 0.26f, -0.16f, 0.49f)
                curveToRelative(-0.05f, 0.39f, -0.36f, 0.68f, -0.75f, 0.68f)
                horizontalLineToRelative(-0.03f)
                curveToRelative(-0.44f, 0f, -0.79f, -0.38f, -0.75f, -0.82f)
                curveToRelative(0.03f, -0.27f, 0.09f, -0.57f, 0.25f, -0.84f)
                curveToRelative(0.41f, -0.73f, 1.18f, -1.16f, 1.63f, -1.8f)
                curveToRelative(0.48f, -0.68f, 0.21f, -1.94f, -1.14f, -1.94f)
                curveToRelative(-0.61f, 0f, -1.01f, 0.32f, -1.26f, 0.7f)
                curveToRelative(-0.19f, 0.29f, -0.57f, 0.39f, -0.89f, 0.25f)
                curveToRelative(-0.42f, -0.18f, -0.6f, -0.7f, -0.34f, -1.07f)
                curveTo(10.03f, 6.55f, 10.88f, 6f, 12f, 6f)
                curveToRelative(1.23f, 0f, 2.08f, 0.56f, 2.51f, 1.26f)
                curveToRelative(0.36f, 0.61f, 0.58f, 1.73f, 0.01f, 2.57f)
                close()
            }
        }.build()
        return _NotListedLocation!!
    }

@Suppress("ObjectPropertyName")
private var _NotListedLocation: ImageVector? = null
