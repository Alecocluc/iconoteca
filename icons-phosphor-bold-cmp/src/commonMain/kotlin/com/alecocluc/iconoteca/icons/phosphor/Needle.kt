package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Needle: ImageVector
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
                moveTo(215.11f, 40.89f)
                arcToRelative(44f, 44f, 0f, false, false, -62.22f, 0f)
                lineToRelative(-24f, 24f)
                arcToRelative(11.88f, 11.88f, 0f, false, false, -3.34f, 6.45f)
                curveTo(118.4f, 113f, 55.31f, 183.7f, 31.55f, 207.48f)
                lineToRelative(0f, 0f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, 17f)
                horizontalLineToRelative(0f)
                curveToRelative(23.75f, -23.73f, 94.49f, -86.88f, 136.18f, -94f)
                arcToRelative(12f, 12f, 0f, false, false, 6.45f, -3.34f)
                lineToRelative(24f, -24f)
                arcToRelative(44f, 44f, 0f, false, false, 0f, -62.22f)
                close()
                moveToRelative(-17f, 45.25f)
                lineToRelative(-21.42f, 21.43f)
                curveToRelative(-14.85f, 3.31f, -32.4f, 11.41f, -52.47f, 24.18f)
                curveToRelative(12.77f, -20.07f, 20.87f, -37.62f, 24.18f, -52.47f)
                lineToRelative(21.43f, -21.42f)
                arcToRelative(20f, 20f, 0f, true, true, 28.28f, 28.28f)
                close()
            }
        }.build()
        return _Needle!!
    }

@Suppress("ObjectPropertyName")
private var _Needle: ImageVector? = null
