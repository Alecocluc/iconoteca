package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Spade: ImageVector
    get() {
        if (_Spade != null) {
            return _Spade!!
        }
        _Spade = ImageVector.Builder(
            name = "Spade",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(178.56f, 52.93f)
                arcToRelative(281.08f, 281.08f, 0f, false, false, -48.77f, -32.51f)
                arcToRelative(4f, 4f, 0f, false, false, -3.58f, 0f)
                arcTo(281.08f, 281.08f, 0f, false, false, 77.44f, 52.93f)
                curveTo(45.1f, 79.88f, 28f, 108.61f, 28f, 136f)
                arcToRelative(52f, 52f, 0f, false, false, 76.46f, 45.89f)
                lineToRelative(-12.29f, 41f)
                arcTo(4f, 4f, 0f, false, false, 96f, 228f)
                horizontalLineToRelative(64f)
                arcToRelative(4f, 4f, 0f, false, false, 3.83f, -5.15f)
                lineToRelative(-12.29f, -41f)
                arcTo(52f, 52f, 0f, false, false, 228f, 136f)
                curveTo(228f, 108.61f, 210.9f, 79.88f, 178.56f, 52.93f)
                close()
                moveTo(176f, 180f)
                arcToRelative(44f, 44f, 0f, false, true, -28.92f, -10.84f)
                arcToRelative(4f, 4f, 0f, false, false, -6.46f, 4.17f)
                lineToRelative(14f, 46.67f)
                horizontalLineTo(101.38f)
                lineToRelative(14f, -46.67f)
                arcToRelative(4f, 4f, 0f, false, false, -6.46f, -4.17f)
                arcTo(44f, 44f, 0f, false, true, 36f, 136f)
                curveToRelative(0f, -56.06f, 79f, -100.56f, 92f, -107.49f)
                curveToRelative(13f, 6.93f, 92f, 51.38f, 92f, 107.49f)
                arcTo(44.05f, 44.05f, 0f, false, true, 176f, 180f)
                close()
            }
        }.build()
        return _Spade!!
    }

@Suppress("ObjectPropertyName")
private var _Spade: ImageVector? = null
