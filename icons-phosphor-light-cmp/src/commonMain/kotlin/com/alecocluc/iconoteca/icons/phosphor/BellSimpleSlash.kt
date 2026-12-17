package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.BellSimpleSlash: ImageVector
    get() {
        if (_BellSimpleSlash != null) {
            return _BellSimpleSlash!!
        }
        _BellSimpleSlash = ImageVector.Builder(
            name = "BellSimpleSlash",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(52.44f, 36f)
                arcTo(6f, 6f, 0f, false, false, 43.56f, 44f)
                lineTo(61.31f, 63.56f)
                arcTo(77.45f, 77.45f, 0f, false, false, 50f, 104f)
                curveToRelative(0f, 35.74f, -8.42f, 63.2f, -14.08f, 72.94f)
                arcTo(14f, 14f, 0f, false, false, 48f, 198f)
                horizontalLineTo(183.53f)
                lineToRelative(20f, 22f)
                arcToRelative(6f, 6f, 0f, false, false, 8.88f, -8.08f)
                close()
                moveTo(48f, 186f)
                arcToRelative(1.9f, 1.9f, 0f, false, true, -1.7f, -1f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, -2f)
                curveTo(53.86f, 170f, 62f, 139.69f, 62f, 104f)
                arcToRelative(65.63f, 65.63f, 0f, false, true, 7.78f, -31.12f)
                lineTo(172.62f, 186f)
                close()
                moveToRelative(118f, 38f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(64f)
                arcTo(6f, 6f, 0f, false, true, 166f, 224f)
                close()
                moveToRelative(47.27f, -46.62f)
                arcToRelative(5.88f, 5.88f, 0f, false, true, -2.2f, 0.42f)
                arcToRelative(6f, 6f, 0f, false, true, -5.58f, -3.81f)
                curveToRelative(-7.2f, -18.31f, -11.49f, -44.48f, -11.49f, -70f)
                arcTo(66f, 66f, 0f, false, false, 95.45f, 46.57f)
                arcToRelative(6f, 6f, 0f, true, true, -5.93f, -10.43f)
                arcTo(78f, 78f, 0f, false, true, 206f, 104f)
                curveToRelative(0f, 35.7f, 8.16f, 59.24f, 10.66f, 65.61f)
                arcTo(6f, 6f, 0f, false, true, 213.27f, 177.38f)
                close()
            }
        }.build()
        return _BellSimpleSlash!!
    }

@Suppress("ObjectPropertyName")
private var _BellSimpleSlash: ImageVector? = null
