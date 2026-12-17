package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Keyhole: ImageVector
    get() {
        if (_Keyhole != null) {
            return _Keyhole!!
        }
        _Keyhole = ImageVector.Builder(
            name = "Keyhole",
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
                moveToRelative(0f, 192f)
                arcToRelative(92f, 92f, 0f, true, true, 92f, -92f)
                arcTo(92.1f, 92.1f, 0f, false, true, 128f, 220f)
                close()
                moveToRelative(36f, -108f)
                arcToRelative(36f, 36f, 0f, true, false, -59.55f, 27.22f)
                lineTo(92.57f, 169f)
                arcTo(8f, 8f, 0f, false, false, 100f, 180f)
                horizontalLineToRelative(56f)
                arcToRelative(8f, 8f, 0f, false, false, 7.43f, -11f)
                lineToRelative(-11.88f, -29.82f)
                arcTo(36.11f, 36.11f, 0f, false, false, 164f, 112f)
                close()
                moveToRelative(-21f, 27.42f)
                lineTo(156f, 172f)
                horizontalLineTo(100f)
                lineToRelative(13f, -32.58f)
                arcToRelative(4f, 4f, 0f, false, false, -1.37f, -4.72f)
                arcToRelative(28f, 28f, 0f, true, true, 32.78f, 0f)
                arcTo(4f, 4f, 0f, false, false, 143f, 139.42f)
                close()
            }
        }.build()
        return _Keyhole!!
    }

@Suppress("ObjectPropertyName")
private var _Keyhole: ImageVector? = null
