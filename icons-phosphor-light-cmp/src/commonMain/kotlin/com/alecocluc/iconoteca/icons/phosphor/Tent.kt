package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Tent: ImageVector
    get() {
        if (_Tent != null) {
            return _Tent!!
        }
        _Tent = ImageVector.Builder(
            name = "Tent",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(253.48f, 197.56f)
                lineToRelative(-64f, -144f)
                arcTo(6f, 6f, 0f, false, false, 184f, 50f)
                horizontalLineTo(72f)
                arcToRelative(6f, 6f, 0f, false, false, -5.45f, 3.51f)
                lineToRelative(0f, 0.05f)
                lineToRelative(0f, 0.09f)
                verticalLineToRelative(0f)
                lineTo(2.52f, 197.56f)
                arcTo(6f, 6f, 0f, false, false, 8f, 206f)
                horizontalLineTo(248f)
                arcToRelative(6f, 6f, 0f, false, false, 5.48f, -8.44f)
                close()
                moveTo(66f, 84.27f)
                verticalLineTo(194f)
                horizontalLineTo(17.23f)
                close()
                moveTo(78f, 194f)
                verticalLineTo(84.27f)
                lineTo(126.77f, 194f)
                close()
                moveToRelative(61.9f, 0f)
                lineTo(81.23f, 62f)
                horizontalLineTo(180.1f)
                lineToRelative(58.67f, 132f)
                close()
            }
        }.build()
        return _Tent!!
    }

@Suppress("ObjectPropertyName")
private var _Tent: ImageVector? = null
