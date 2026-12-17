package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Needle: ImageVector
    get() {
        if (_Needle != null) {
            return _Needle!!
        }
        _Needle = ImageVector.Builder(
            name = "Needle",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(186.83f, 69.17f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 5.66f)
                lineToRelative(-16f, 16f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, -5.66f)
                lineToRelative(16f, -16f)
                arcTo(4f, 4f, 0f, false, true, 186.83f, 69.17f)
                close()
                moveTo(220f, 72f)
                arcToRelative(35.76f, 35.76f, 0f, false, true, -10.54f, 25.46f)
                lineToRelative(-24f, 24f)
                arcToRelative(4.05f, 4.05f, 0f, false, true, -2.16f, 1.11f)
                curveToRelative(-21.65f, 3.72f, -52.74f, 21.46f, -89.91f, 51.33f)
                curveToRelative(-28.34f, 22.77f, -50.34f, 44.71f, -50.56f, 44.93f)
                lineToRelative(-0.24f, 0.22f)
                horizontalLineToRelative(0f)
                arcToRelative(4f, 4f, 0f, false, true, -5.42f, -5.88f)
                horizontalLineToRelative(0f)
                curveTo(37.39f, 213f, 59.33f, 191f, 82.1f, 162.61f)
                curveTo(112f, 125.44f, 129.71f, 94.35f, 133.43f, 72.7f)
                arcToRelative(4.05f, 4.05f, 0f, false, true, 1.11f, -2.16f)
                lineToRelative(24f, -24f)
                arcTo(36f, 36f, 0f, false, true, 220f, 72f)
                close()
                moveToRelative(-8f, 0f)
                arcToRelative(28f, 28f, 0f, false, false, -47.8f, -19.8f)
                lineTo(141.08f, 75.32f)
                curveToRelative(-5.33f, 28f, -29.48f, 63.42f, -52.51f, 92.11f)
                curveToRelative(28.69f, -23f, 64.16f, -47.18f, 92.11f, -52.52f)
                lineTo(203.8f, 91.8f)
                arcTo(27.81f, 27.81f, 0f, false, false, 212f, 72f)
                close()
            }
        }.build()
        return _Needle!!
    }

@Suppress("ObjectPropertyName")
private var _Needle: ImageVector? = null
