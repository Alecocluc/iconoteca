package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ShareFat: ImageVector
    get() {
        if (_ShareFat != null) {
            return _ShareFat!!
        }
        _ShareFat = ImageVector.Builder(
            name = "ShareFat",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(152f, 192f)
                verticalLineTo(144f)
                curveToRelative(-61.4f, 0f, -104.61f, 37.19f, -121.07f, 54.72f)
                arcToRelative(4f, 4f, 0f, false, true, -6.9f, -3.18f)
                curveTo(31.51f, 130.45f, 99.19f, 80f, 152f, 80f)
                verticalLineTo(32f)
                lineToRelative(80f, 80f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(237.66f, 106.35f)
                lineToRelative(-80f, -80f)
                arcTo(8f, 8f, 0f, false, false, 144f, 32f)
                verticalLineTo(72.35f)
                curveToRelative(-25.94f, 2.22f, -54.59f, 14.92f, -78.16f, 34.91f)
                curveToRelative(-28.38f, 24.08f, -46.05f, 55.11f, -49.76f, 87.37f)
                arcToRelative(12f, 12f, 0f, false, false, 20.68f, 9.58f)
                horizontalLineToRelative(0f)
                curveToRelative(11f, -11.71f, 50.14f, -48.74f, 107.24f, -52f)
                verticalLineTo(192f)
                arcToRelative(8f, 8f, 0f, false, false, 13.66f, 5.65f)
                lineToRelative(80f, -80f)
                arcTo(8f, 8f, 0f, false, false, 237.66f, 106.35f)
                close()
                moveTo(160f, 172.69f)
                verticalLineTo(144f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                curveToRelative(-28.08f, 0f, -55.43f, 7.33f, -81.29f, 21.8f)
                arcToRelative(196.17f, 196.17f, 0f, false, false, -36.57f, 26.52f)
                curveToRelative(5.8f, -23.84f, 20.42f, -46.51f, 42.05f, -64.86f)
                curveTo(99.41f, 99.77f, 127.75f, 88f, 152f, 88f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(51.32f)
                lineTo(220.69f, 112f)
                close()
            }
        }.build()
        return _ShareFat!!
    }

@Suppress("ObjectPropertyName")
private var _ShareFat: ImageVector? = null
