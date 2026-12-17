package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.BeachAccess: ImageVector
    get() {
        if (_BeachAccess != null) {
            return _BeachAccess!!
        }
        _BeachAccess = ImageVector.Builder(
            name = "BeachAccess",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(7.6f, 7.6f)
                curveToRelative(-0.47f, 2.34f, 0.03f, 4.78f, 1.39f, 6.83f)
                lineToRelative(5.45f, -5.45f)
                arcToRelative(9.126f, 9.126f, 0f, false, false, -5.08f, -1.56f)
                curveToRelative(-0.6f, 0f, -1.19f, 0.06f, -1.76f, 0.18f)
                close()
                moveTo(13.12f, 5f)
                curveToRelative(-0.93f, 0f, -1.82f, 0.16f, -2.67f, 0.46f)
                curveToRelative(1.91f, 0.19f, 3.79f, 0.89f, 5.44f, 2.07f)
                lineToRelative(1.39f, -1.39f)
                arcTo(8.126f, 8.126f, 0f, false, false, 13.12f, 5f)
                close()
                moveTo(5f, 13.12f)
                curveToRelative(0f, 1.49f, 0.4f, 2.91f, 1.14f, 4.15f)
                lineToRelative(1.39f, -1.39f)
                arcToRelative(11.247f, 11.247f, 0f, false, true, -2.07f, -5.44f)
                curveToRelative(-0.3f, 0.86f, -0.46f, 1.76f, -0.46f, 2.68f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(13.126f, 14.56f)
                lineToRelative(1.428f, -1.428f)
                lineToRelative(6.442f, 6.442f)
                lineToRelative(-1.43f, 1.428f)
                close()
                moveTo(13.12f, 3f)
                curveToRelative(-2.58f, 0f, -5.16f, 0.98f, -7.14f, 2.95f)
                lineToRelative(-0.01f, 0.01f)
                curveToRelative(-3.95f, 3.95f, -3.95f, 10.36f, 0f, 14.31f)
                lineToRelative(14.3f, -14.31f)
                arcTo(10.086f, 10.086f, 0f, false, false, 13.12f, 3f)
                close()
                moveTo(6.14f, 17.27f)
                arcToRelative(8.063f, 8.063f, 0f, false, true, -0.68f, -6.82f)
                curveToRelative(0.19f, 1.91f, 0.89f, 3.79f, 2.07f, 5.44f)
                lineToRelative(-1.39f, 1.38f)
                close()
                moveToRelative(2.84f, -2.84f)
                curveTo(7.63f, 12.38f, 7.12f, 9.93f, 7.6f, 7.6f)
                curveToRelative(0.58f, -0.12f, 1.16f, -0.18f, 1.75f, -0.18f)
                curveToRelative(1.8f, 0f, 3.55f, 0.55f, 5.08f, 1.56f)
                lineToRelative(-5.45f, 5.45f)
                close()
                moveToRelative(1.47f, -8.97f)
                arcToRelative(8.063f, 8.063f, 0f, false, true, 6.82f, 0.68f)
                lineToRelative(-1.39f, 1.39f)
                arcToRelative(11.25f, 11.25f, 0f, false, false, -5.43f, -2.07f)
                close()
            }
        }.build()
        return _BeachAccess!!
    }

@Suppress("ObjectPropertyName")
private var _BeachAccess: ImageVector? = null
