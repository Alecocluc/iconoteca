package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Celebration: ImageVector
    get() {
        if (_Celebration != null) {
            return _Celebration!!
        }
        _Celebration = ImageVector.Builder(
            name = "Celebration",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveToRelative(12.35f, 16.18f)
                lineToRelative(-4.53f, -4.53f)
                lineTo(5.3f, 18.7f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(2f, 22f)
                lineToRelative(14f, -5f)
                lineToRelative(-9f, -9f)
                lineToRelative(-5f, 14f)
                close()
                moveToRelative(10.35f, -5.82f)
                lineTo(5.3f, 18.7f)
                lineToRelative(2.52f, -7.05f)
                lineToRelative(4.53f, 4.53f)
                close()
                moveToRelative(2.18f, -3.65f)
                lineToRelative(5.59f, -5.59f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.77f, 0f)
                lineToRelative(0.59f, 0.59f)
                lineToRelative(1.06f, -1.06f)
                lineToRelative(-0.59f, -0.59f)
                arcToRelative(2.758f, 2.758f, 0f, false, false, -3.89f, 0f)
                lineToRelative(-5.59f, 5.59f)
                lineToRelative(1.06f, 1.06f)
                close()
                moveTo(9.47f, 7.47f)
                lineToRelative(1.06f, 1.06f)
                lineToRelative(0.59f, -0.59f)
                arcToRelative(2.758f, 2.758f, 0f, false, false, 0f, -3.89f)
                lineToRelative(-0.59f, -0.59f)
                lineToRelative(-1.06f, 1.07f)
                lineToRelative(0.59f, 0.59f)
                curveToRelative(0.48f, 0.48f, 0.48f, 1.28f, 0f, 1.76f)
                lineToRelative(-0.59f, 0.59f)
                close()
                moveToRelative(7.59f, 4.41f)
                lineToRelative(-1.59f, 1.59f)
                lineToRelative(1.06f, 1.06f)
                lineToRelative(1.59f, -1.59f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.77f, 0f)
                lineToRelative(1.61f, 1.61f)
                lineToRelative(1.06f, -1.06f)
                lineToRelative(-1.61f, -1.61f)
                arcToRelative(2.758f, 2.758f, 0f, false, false, -3.89f, 0f)
                close()
                moveToRelative(-2f, -6f)
                lineToRelative(-3.59f, 3.59f)
                lineToRelative(1.06f, 1.06f)
                lineToRelative(3.59f, -3.59f)
                arcToRelative(2.758f, 2.758f, 0f, false, false, 0f, -3.89f)
                lineToRelative(-1.59f, -1.59f)
                lineToRelative(-1.06f, 1.06f)
                lineToRelative(1.59f, 1.59f)
                curveToRelative(0.48f, 0.49f, 0.48f, 1.29f, 0f, 1.77f)
                close()
            }
        }.build()
        return _Celebration!!
    }

@Suppress("ObjectPropertyName")
private var _Celebration: ImageVector? = null
