package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Fire: ImageVector
    get() {
        if (_Fire != null) {
            return _Fire!!
        }
        _Fire = ImageVector.Builder(
            name = "Fire",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(179.94f, 152.67f)
                arcToRelative(53.51f, 53.51f, 0f, false, true, -43.28f, 43.27f)
                arcToRelative(3.68f, 3.68f, 0f, false, true, -0.66f, 0.06f)
                arcToRelative(4f, 4f, 0f, false, true, -0.66f, -7.94f)
                curveToRelative(18.18f, -3.06f, 33.63f, -18.51f, 36.72f, -36.73f)
                arcToRelative(4f, 4f, 0f, false, true, 7.88f, 1.34f)
                close()
                moveTo(212f, 144f)
                arcToRelative(84f, 84f, 0f, false, true, -168f, 0f)
                curveToRelative(0f, -27f, 10.71f, -54.75f, 31.84f, -82.43f)
                arcToRelative(4f, 4f, 0f, false, true, 6f, -0.44f)
                lineToRelative(28.55f, 27.7f)
                lineToRelative(24.15f, -66.2f)
                arcToRelative(4f, 4f, 0f, false, true, 6.31f, -1.71f)
                curveTo(162.22f, 38.69f, 212f, 86.24f, 212f, 144f)
                close()
                moveToRelative(-8f, 0f)
                curveToRelative(0f, -50.82f, -41.73f, -93.91f, -63.94f, -113.23f)
                lineToRelative(-24.3f, 66.6f)
                arcToRelative(4f, 4f, 0f, false, true, -6.55f, 1.5f)
                lineTo(79.5f, 70f)
                curveTo(61.25f, 95.07f, 52f, 119.93f, 52f, 144f)
                arcToRelative(76f, 76f, 0f, false, false, 152f, 0f)
                close()
            }
        }.build()
        return _Fire!!
    }

@Suppress("ObjectPropertyName")
private var _Fire: ImageVector? = null
