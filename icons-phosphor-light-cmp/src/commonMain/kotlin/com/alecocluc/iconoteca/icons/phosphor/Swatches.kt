package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Swatches: ImageVector
    get() {
        if (_Swatches != null) {
            return _Swatches!!
        }
        _Swatches = ImageVector.Builder(
            name = "Swatches",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(78f, 180f)
                arcToRelative(10f, 10f, 0f, true, true, -10f, -10f)
                arcTo(10f, 10f, 0f, false, true, 78f, 180f)
                close()
                moveToRelative(152f, -23.81f)
                verticalLineTo(208f)
                arcToRelative(14f, 14f, 0f, false, true, -14f, 14f)
                horizontalLineTo(68f)
                arcToRelative(44.18f, 44.18f, 0f, false, true, -7.58f, -0.65f)
                arcToRelative(42f, 42f, 0f, false, true, -33.81f, -48.64f)
                lineToRelative(25f, -143.13f)
                arcTo(13.94f, 13.94f, 0f, false, true, 67.82f, 18.22f)
                lineToRelative(54.67f, 9.72f)
                arcToRelative(14f, 14f, 0f, false, true, 11.3f, 16.21f)
                lineToRelative(-12.67f, 72.44f)
                lineToRelative(71f, -25.75f)
                arcToRelative(14f, 14f, 0f, false, true, 17.89f, 8.32f)
                lineToRelative(19.09f, 52.22f)
                arcTo(15.66f, 15.66f, 0f, false, true, 230f, 156.19f)
                close()
                moveToRelative(-133.07f, 29f)
                lineTo(122f, 42.08f)
                arcToRelative(2f, 2f, 0f, false, false, -1.58f, -2.32f)
                lineTo(65.72f, 30f)
                lineToRelative(-0.34f, 0f)
                arcToRelative(1.84f, 1.84f, 0f, false, false, -1.07f, 0.35f)
                arcToRelative(2f, 2f, 0f, false, false, -0.82f, 1.3f)
                lineToRelative(-25f, 143.13f)
                arcToRelative(30f, 30f, 0f, false, false, 24.09f, 34.76f)
                arcToRelative(29.25f, 29.25f, 0f, false, false, 22f, -4.89f)
                arcToRelative(29.81f, 29.81f, 0f, false, false, 12.33f, -19.44f)
                close()
                moveToRelative(8.25f, 13.17f)
                lineTo(216.71f, 158f)
                arcToRelative(2f, 2f, 0f, false, false, 1.11f, -1f)
                arcToRelative(1.86f, 1.86f, 0f, false, false, 0.06f, -1.46f)
                lineToRelative(-19.09f, -52.21f)
                arcToRelative(2f, 2f, 0f, false, false, -2.53f, -1.17f)
                lineToRelative(-77.53f, 28.09f)
                lineToRelative(-10f, 57.07f)
                arcTo(41.9f, 41.9f, 0f, false, true, 105.18f, 198.38f)
                close()
                moveTo(218f, 170.27f)
                lineTo(108.35f, 210f)
                horizontalLineTo(216f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                close()
            }
        }.build()
        return _Swatches!!
    }

@Suppress("ObjectPropertyName")
private var _Swatches: ImageVector? = null
