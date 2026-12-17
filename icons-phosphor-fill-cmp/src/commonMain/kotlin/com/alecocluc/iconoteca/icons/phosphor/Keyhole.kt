package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Keyhole: ImageVector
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
                moveTo(128f, 24f)
                arcTo(104f, 104f, 0f, true, false, 232f, 128f)
                arcTo(104.11f, 104.11f, 0f, false, false, 128f, 24f)
                close()
                moveToRelative(0f, 192f)
                arcToRelative(88f, 88f, 0f, true, true, 88f, -88f)
                arcTo(88.1f, 88.1f, 0f, false, true, 128f, 216f)
                close()
                moveToRelative(22.58f, -80f)
                lineToRelative(12.56f, 31.55f)
                arcTo(12f, 12f, 0f, false, true, 152f, 184f)
                horizontalLineTo(104f)
                arcToRelative(12f, 12f, 0f, false, true, -11.14f, -16.44f)
                lineTo(105.42f, 136f)
                arcToRelative(36f, 36f, 0f, true, true, 45.16f, 0f)
                close()
            }
        }.build()
        return _Keyhole!!
    }

@Suppress("ObjectPropertyName")
private var _Keyhole: ImageVector? = null
