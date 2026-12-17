package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Bell: ImageVector
    get() {
        if (_Bell != null) {
            return _Bell!!
        }
        _Bell = ImageVector.Builder(
            name = "Bell",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(225.29f, 165.93f)
                curveTo(216.61f, 151f, 212f, 129.57f, 212f, 104f)
                arcToRelative(84f, 84f, 0f, false, false, -168f, 0f)
                curveToRelative(0f, 25.58f, -4.59f, 47f, -13.27f, 61.93f)
                arcTo(20.08f, 20.08f, 0f, false, false, 30.66f, 186f)
                arcTo(19.77f, 19.77f, 0f, false, false, 48f, 196f)
                horizontalLineTo(84.18f)
                arcToRelative(44f, 44f, 0f, false, false, 87.64f, 0f)
                horizontalLineTo(208f)
                arcToRelative(19.77f, 19.77f, 0f, false, false, 17.31f, -10f)
                arcTo(20.08f, 20.08f, 0f, false, false, 225.29f, 165.93f)
                close()
                moveTo(128f, 212f)
                arcToRelative(20f, 20f, 0f, false, true, -19.6f, -16f)
                horizontalLineToRelative(39.2f)
                arcTo(20f, 20f, 0f, false, true, 128f, 212f)
                close()
                moveTo(54.66f, 172f)
                curveTo(63.51f, 154f, 68f, 131.14f, 68f, 104f)
                arcToRelative(60f, 60f, 0f, false, true, 120f, 0f)
                curveToRelative(0f, 27.13f, 4.48f, 50f, 13.33f, 68f)
                close()
            }
        }.build()
        return _Bell!!
    }

@Suppress("ObjectPropertyName")
private var _Bell: ImageVector? = null
