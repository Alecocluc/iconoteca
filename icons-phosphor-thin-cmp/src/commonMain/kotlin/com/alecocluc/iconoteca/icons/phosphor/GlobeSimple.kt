package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.GlobeSimple: ImageVector
    get() {
        if (_GlobeSimple != null) {
            return _GlobeSimple!!
        }
        _GlobeSimple = ImageVector.Builder(
            name = "GlobeSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 28f)
                arcTo(100f, 100f, 0f, true, false, 228f, 128f)
                arcTo(100.11f, 100.11f, 0f, false, false, 128f, 28f)
                close()
                moveToRelative(91.91f, 96f)
                horizontalLineToRelative(-48f)
                curveToRelative(-0.83f, -32.93f, -11.88f, -64.09f, -30.79f, -87.06f)
                arcTo(92.16f, 92.16f, 0f, false, true, 219.91f, 124f)
                close()
                moveTo(128f, 220f)
                arcToRelative(3.76f, 3.76f, 0f, false, true, -2.78f, -1.23f)
                curveTo(104.91f, 196.9f, 93f, 165.46f, 92.06f, 132f)
                horizontalLineToRelative(71.88f)
                curveToRelative(-0.89f, 33.46f, -12.85f, 64.9f, -33.16f, 86.77f)
                arcTo(3.76f, 3.76f, 0f, false, true, 128f, 220f)
                close()
                moveTo(92.06f, 124f)
                curveToRelative(0.89f, -33.46f, 12.85f, -64.9f, 33.16f, -86.77f)
                arcToRelative(3.76f, 3.76f, 0f, false, true, 5.56f, 0f)
                curveTo(151.09f, 59.1f, 163.05f, 90.54f, 163.94f, 124f)
                close()
                moveToRelative(22.79f, -87.06f)
                curveToRelative(-18.91f, 23f, -30f, 54.13f, -30.79f, 87.06f)
                horizontalLineToRelative(-48f)
                arcTo(92.16f, 92.16f, 0f, false, true, 114.85f, 36.94f)
                close()
                moveTo(36.09f, 132f)
                horizontalLineToRelative(48f)
                curveToRelative(0.83f, 32.93f, 11.88f, 64.09f, 30.79f, 87.06f)
                arcTo(92.16f, 92.16f, 0f, false, true, 36.09f, 132f)
                close()
                moveToRelative(105.06f, 87.06f)
                curveToRelative(18.91f, -23f, 30f, -54.13f, 30.79f, -87.06f)
                horizontalLineToRelative(48f)
                arcTo(92.16f, 92.16f, 0f, false, true, 141.15f, 219.06f)
                close()
            }
        }.build()
        return _GlobeSimple!!
    }

@Suppress("ObjectPropertyName")
private var _GlobeSimple: ImageVector? = null
