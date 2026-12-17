package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.BellSlash: ImageVector
    get() {
        if (_BellSlash != null) {
            return _BellSlash!!
        }
        _BellSlash = ImageVector.Builder(
            name = "BellSlash",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216.88f, 207.93f)
                lineToRelative(-160f, -176f)
                arcTo(12f, 12f, 0f, true, false, 39.12f, 48.07f)
                lineToRelative(14.8f, 16.29f)
                arcTo(83.58f, 83.58f, 0f, false, false, 44f, 104f)
                curveToRelative(0f, 25.58f, -4.59f, 47f, -13.27f, 61.93f)
                arcTo(20.08f, 20.08f, 0f, false, false, 30.68f, 186f)
                arcTo(19.75f, 19.75f, 0f, false, false, 48f, 196f)
                horizontalLineTo(84.19f)
                arcToRelative(44f, 44f, 0f, false, false, 87.62f, 0f)
                horizontalLineToRelative(1.79f)
                lineToRelative(25.52f, 28.07f)
                arcToRelative(12f, 12f, 0f, false, false, 17.76f, -16.14f)
                close()
                moveTo(68f, 104f)
                arcToRelative(59.84f, 59.84f, 0f, false, true, 3.52f, -20.29f)
                lineTo(151.78f, 172f)
                horizontalLineTo(54.68f)
                curveTo(63.52f, 154f, 68f, 131.14f, 68f, 104f)
                close()
                moveToRelative(60f, 108f)
                arcToRelative(20f, 20f, 0f, false, true, -19.6f, -16f)
                horizontalLineToRelative(39.2f)
                arcTo(20f, 20f, 0f, false, true, 128f, 212f)
                close()
                moveTo(88.89f, 42.35f)
                arcToRelative(12f, 12f, 0f, false, true, 6.37f, -15.73f)
                arcTo(84f, 84f, 0f, false, true, 212f, 104f)
                curveToRelative(0f, 18.68f, 2.38f, 34.93f, 7.07f, 48.28f)
                arcToRelative(12f, 12f, 0f, true, true, -22.64f, 8f)
                curveTo(190.83f, 144.32f, 188f, 125.4f, 188f, 104f)
                arcToRelative(60f, 60f, 0f, false, false, -83.38f, -55.28f)
                arcTo(12f, 12f, 0f, false, true, 88.89f, 42.35f)
                close()
            }
        }.build()
        return _BellSlash!!
    }

@Suppress("ObjectPropertyName")
private var _BellSlash: ImageVector? = null
