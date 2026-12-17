package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Bicycle: ImageVector
    get() {
        if (_Bicycle != null) {
            return _Bicycle!!
        }
        _Bicycle = ImageVector.Builder(
            name = "Bicycle",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(248f, 160f)
                arcToRelative(40f, 40f, 0f, true, true, -40f, -40f)
                arcTo(40f, 40f, 0f, false, true, 248f, 160f)
                close()
                moveTo(48f, 120f)
                arcToRelative(40f, 40f, 0f, true, false, 40f, 40f)
                arcTo(40f, 40f, 0f, false, false, 48f, 120f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 112f)
                arcToRelative(47.81f, 47.81f, 0f, false, false, -16.93f, 3.09f)
                lineTo(165.93f, 72f)
                horizontalLineTo(192f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                arcToRelative(24f, 24f, 0f, false, false, -24f, -24f)
                horizontalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, false, -6.91f, 12f)
                lineToRelative(11.65f, 20f)
                horizontalLineTo(99.26f)
                lineTo(82.91f, 60f)
                arcTo(8f, 8f, 0f, false, false, 76f, 56f)
                horizontalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(71.41f)
                lineTo(85.12f, 95.51f)
                lineTo(69.41f, 117.06f)
                arcToRelative(48.13f, 48.13f, 0f, true, false, 12.92f, 9.44f)
                lineToRelative(11.59f, -15.9f)
                lineTo(125.09f, 164f)
                arcTo(8f, 8f, 0f, true, false, 138.91f, 156f)
                lineToRelative(-30.32f, -52f)
                horizontalLineToRelative(57.48f)
                lineToRelative(11.19f, 19.17f)
                arcTo(48f, 48f, 0f, true, false, 208f, 112f)
                close()
                moveTo(80f, 160f)
                arcToRelative(32f, 32f, 0f, true, true, -20.21f, -29.74f)
                lineToRelative(-18.25f, 25f)
                arcToRelative(8f, 8f, 0f, true, false, 12.92f, 9.42f)
                lineToRelative(18.25f, -25f)
                arcTo(31.88f, 31.88f, 0f, false, true, 80f, 160f)
                close()
                moveToRelative(128f, 32f)
                arcToRelative(32f, 32f, 0f, false, true, -22.51f, -54.72f)
                lineTo(201.09f, 164f)
                arcTo(8f, 8f, 0f, true, false, 214.91f, 156f)
                lineTo(199.3f, 129.21f)
                arcTo(32f, 32f, 0f, true, true, 208f, 192f)
                close()
            }
        }.build()
        return _Bicycle!!
    }

@Suppress("ObjectPropertyName")
private var _Bicycle: ImageVector? = null
