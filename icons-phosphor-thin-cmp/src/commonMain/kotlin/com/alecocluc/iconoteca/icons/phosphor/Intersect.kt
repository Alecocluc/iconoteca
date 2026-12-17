package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Intersect: ImageVector
    get() {
        if (_Intersect != null) {
            return _Intersect!!
        }
        _Intersect = ImageVector.Builder(
            name = "Intersect",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(171.17f, 84.83f)
                arcToRelative(76f, 76f, 0f, true, false, -86.34f, 86.34f)
                arcToRelative(76f, 76f, 0f, true, false, 86.34f, -86.34f)
                close()
                moveTo(28f, 96f)
                arcTo(68f, 68f, 0f, false, true, 162.93f, 84.07f)
                curveToRelative(-1f, 0f, -2f, -0.07f, -2.93f, -0.07f)
                arcToRelative(76.08f, 76.08f, 0f, false, false, -76f, 76f)
                curveToRelative(0f, 1f, 0f, 2f, 0.07f, 2.93f)
                arcTo(68.1f, 68.1f, 0f, false, true, 28f, 96f)
                close()
                moveToRelative(136f, 0f)
                arcToRelative(67.59f, 67.59f, 0f, false, true, -7.45f, 30.89f)
                lineTo(129.11f, 99.45f)
                arcTo(67.59f, 67.59f, 0f, false, true, 160f, 92f)
                curveToRelative(1.3f, 0f, 2.6f, 0f, 3.88f, 0.12f)
                curveTo(164f, 93.4f, 164f, 94.7f, 164f, 96f)
                close()
                moveTo(92f, 160f)
                arcToRelative(67.59f, 67.59f, 0f, false, true, 7.45f, -30.89f)
                lineToRelative(27.44f, 27.44f)
                arcTo(67.59f, 67.59f, 0f, false, true, 96f, 164f)
                curveToRelative(-1.3f, 0f, -2.6f, -0.05f, -3.88f, -0.12f)
                curveTo(92.05f, 162.6f, 92f, 161.3f, 92f, 160f)
                close()
                moveToRelative(42f, -7.64f)
                lineTo(103.64f, 122f)
                arcTo(68.74f, 68.74f, 0f, false, true, 122f, 103.64f)
                lineTo(152.36f, 134f)
                arcTo(68.74f, 68.74f, 0f, false, true, 134f, 152.36f)
                close()
                moveTo(160f, 228f)
                arcToRelative(68.1f, 68.1f, 0f, false, true, -66.93f, -56.07f)
                curveToRelative(1f, 0f, 2f, 0.07f, 2.93f, 0.07f)
                arcToRelative(76.08f, 76.08f, 0f, false, false, 76f, -76f)
                curveToRelative(0f, -1f, 0f, -2f, -0.07f, -2.93f)
                arcTo(68f, 68f, 0f, false, true, 160f, 228f)
                close()
            }
        }.build()
        return _Intersect!!
    }

@Suppress("ObjectPropertyName")
private var _Intersect: ImageVector? = null
