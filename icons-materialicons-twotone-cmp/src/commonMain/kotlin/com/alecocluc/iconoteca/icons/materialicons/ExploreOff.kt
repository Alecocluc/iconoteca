package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.ExploreOff: ImageVector
    get() {
        if (_ExploreOff != null) {
            return _ExploreOff!!
        }
        _ExploreOff = ImageVector.Builder(
            name = "ExploreOff",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(12f, 20f)
                curveToRelative(1.48f, 0f, 2.86f, -0.41f, 4.06f, -1.12f)
                lineToRelative(-3.98f, -3.98f)
                lineToRelative(-5.58f, 2.6f)
                lineToRelative(2.59f, -5.58f)
                lineToRelative(-3.97f, -3.98f)
                arcTo(7.932f, 7.932f, 0f, false, false, 4f, 12f)
                curveToRelative(0f, 4.41f, 3.59f, 8f, 8f, 8f)
                close()
                moveToRelative(0f, -16f)
                curveToRelative(-1.48f, 0f, -2.86f, 0.41f, -4.06f, 1.12f)
                lineToRelative(3.98f, 3.98f)
                lineToRelative(5.58f, -2.6f)
                lineToRelative(-2.59f, 5.58f)
                lineToRelative(3.98f, 3.98f)
                curveToRelative(0.7f, -1.2f, 1.11f, -2.58f, 1.11f, -4.06f)
                curveToRelative(0f, -4.41f, -3.59f, -8f, -8f, -8f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(17.5f, 6.5f)
                lineToRelative(-5.58f, 2.59f)
                lineToRelative(2.99f, 2.99f)
                close()
                moveTo(2.1f, 4.93f)
                lineToRelative(1.56f, 1.56f)
                arcTo(9.91f, 9.91f, 0f, false, false, 2f, 12f)
                curveToRelative(0f, 5.52f, 4.48f, 10f, 10f, 10f)
                curveToRelative(2.04f, 0f, 3.93f, -0.61f, 5.51f, -1.66f)
                lineToRelative(1.56f, 1.56f)
                lineToRelative(1.41f, -1.41f)
                lineTo(3.51f, 3.51f)
                lineTo(2.1f, 4.93f)
                close()
                moveToRelative(3.02f, 3.01f)
                lineToRelative(3.98f, 3.98f)
                lineToRelative(-2.6f, 5.58f)
                lineToRelative(5.58f, -2.59f)
                lineToRelative(3.98f, 3.98f)
                curveToRelative(-1.2f, 0.7f, -2.58f, 1.11f, -4.06f, 1.11f)
                curveToRelative(-4.41f, 0f, -8f, -3.59f, -8f, -8f)
                curveToRelative(0f, -1.48f, 0.41f, -2.86f, 1.12f, -4.06f)
                close()
                moveTo(12f, 4f)
                curveToRelative(4.41f, 0f, 8f, 3.59f, 8f, 8f)
                curveToRelative(0f, 1.48f, -0.41f, 2.86f, -1.12f, 4.06f)
                lineToRelative(1.46f, 1.46f)
                arcTo(9.967f, 9.967f, 0f, false, false, 22f, 12f)
                curveToRelative(0f, -5.52f, -4.48f, -10f, -10f, -10f)
                curveToRelative(-2.04f, 0f, -3.93f, 0.61f, -5.51f, 1.66f)
                lineToRelative(1.46f, 1.46f)
                arcTo(7.869f, 7.869f, 0f, false, true, 12f, 4f)
                close()
            }
        }.build()
        return _ExploreOff!!
    }

@Suppress("ObjectPropertyName")
private var _ExploreOff: ImageVector? = null
