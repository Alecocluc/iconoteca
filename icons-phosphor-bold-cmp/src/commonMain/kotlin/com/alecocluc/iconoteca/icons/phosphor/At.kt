package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.At: ImageVector
    get() {
        if (_At != null) {
            return _At!!
        }
        _At = ImageVector.Builder(
            name = "At",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 20f)
                arcToRelative(108f, 108f, 0f, false, false, 0f, 216f)
                curveToRelative(22.27f, 0f, 45.69f, -6.73f, 62.64f, -18f)
                arcToRelative(12f, 12f, 0f, true, false, -13.29f, -20f)
                curveToRelative(-13f, 8.63f, -31.89f, 14f, -49.35f, 14f)
                arcToRelative(84f, 84f, 0f, true, true, 84f, -84f)
                curveToRelative(0f, 9.29f, -1.67f, 17.08f, -4.69f, 21.95f)
                curveToRelative(-2.64f, 4.24f, -6f, 6.05f, -11.31f, 6.05f)
                reflectiveCurveToRelative(-8.67f, -1.81f, -11.31f, -6.05f)
                curveToRelative(-3f, -4.87f, -4.69f, -12.66f, -4.69f, -21.95f)
                verticalLineTo(88f)
                arcToRelative(12f, 12f, 0f, false, false, -23.49f, -3.46f)
                arcToRelative(52f, 52f, 0f, true, false, 8.86f, 79.57f)
                curveTo(172.3f, 174.3f, 182.81f, 180f, 196f, 180f)
                curveToRelative(24.67f, 0f, 40f, -19.92f, 40f, -52f)
                arcTo(108.12f, 108.12f, 0f, false, false, 128f, 20f)
                close()
                moveToRelative(0f, 136f)
                arcToRelative(28f, 28f, 0f, true, true, 28f, -28f)
                arcTo(28f, 28f, 0f, false, true, 128f, 156f)
                close()
            }
        }.build()
        return _At!!
    }

@Suppress("ObjectPropertyName")
private var _At: ImageVector? = null
