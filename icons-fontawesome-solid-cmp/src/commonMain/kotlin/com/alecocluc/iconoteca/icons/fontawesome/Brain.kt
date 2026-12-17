package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Brain: ImageVector
    get() {
        if (_Brain != null) {
            return _Brain!!
        }
        _Brain = ImageVector.Builder(
            name = "Brain",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 56f)
                curveToRelative(0f, -30.9f, 25.1f, -56f, 56f, -56f)
                lineToRelative(24f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                lineToRelative(0f, 448f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                lineToRelative(-32f, 0f)
                curveToRelative(-29.8f, 0f, -54.9f, -20.4f, -62f, -48f)
                curveToRelative(-0.7f, 0f, -1.3f, 0f, -2f, 0f)
                curveToRelative(-44.2f, 0f, -80f, -35.8f, -80f, -80f)
                curveToRelative(0f, -18f, 6f, -34.6f, 16f, -48f)
                curveToRelative(-19.4f, -14.6f, -32f, -37.8f, -32f, -64f)
                curveToRelative(0f, -30.9f, 17.6f, -57.8f, 43.2f, -71.1f)
                curveToRelative(-7.1f, -12f, -11.2f, -26f, -11.2f, -40.9f)
                curveToRelative(0f, -44.2f, 35.8f, -80f, 80f, -80f)
                lineToRelative(0f, -24f)
                close()
                moveToRelative(272f, 0f)
                lineToRelative(0f, 24f)
                curveToRelative(44.2f, 0f, 80f, 35.8f, 80f, 80f)
                curveToRelative(0f, 15f, -4.1f, 29f, -11.2f, 40.9f)
                curveToRelative(25.7f, 13.3f, 43.2f, 40.1f, 43.2f, 71.1f)
                curveToRelative(0f, 26.2f, -12.6f, 49.4f, -32f, 64f)
                curveToRelative(10f, 13.4f, 16f, 30f, 16f, 48f)
                curveToRelative(0f, 44.2f, -35.8f, 80f, -80f, 80f)
                curveToRelative(-0.7f, 0f, -1.3f, 0f, -2f, 0f)
                curveToRelative(-7.1f, 27.6f, -32.2f, 48f, -62f, 48f)
                lineToRelative(-32f, 0f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -448f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                lineToRelative(24f, 0f)
                curveToRelative(30.9f, 0f, 56f, 25.1f, 56f, 56f)
                close()
            }
        }.build()
        return _Brain!!
    }

@Suppress("ObjectPropertyName")
private var _Brain: ImageVector? = null
