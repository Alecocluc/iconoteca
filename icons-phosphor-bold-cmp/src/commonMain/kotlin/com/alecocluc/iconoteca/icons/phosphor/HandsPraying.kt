package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.HandsPraying: ImageVector
    get() {
        if (_HandsPraying != null) {
            return _HandsPraying!!
        }
        _HandsPraying = ImageVector.Builder(
            name = "HandsPraying",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(238.15f, 177.18f)
                lineToRelative(-35.53f, -35.53f)
                lineTo(166.45f, 22.3f)
                arcTo(25.75f, 25.75f, 0f, false, false, 128f, 8f)
                arcTo(25.75f, 25.75f, 0f, false, false, 89.55f, 22.3f)
                lineTo(53.38f, 141.65f)
                lineTo(17.85f, 177.18f)
                arcToRelative(20f, 20f, 0f, false, false, 0f, 28.28f)
                lineToRelative(32.69f, 32.69f)
                arcToRelative(20f, 20f, 0f, false, false, 28.28f, 0f)
                lineToRelative(48.29f, -48.28f)
                curveToRelative(0.31f, -0.31f, 0.6f, -0.62f, 0.89f, -0.94f)
                curveToRelative(0.29f, 0.32f, 0.58f, 0.63f, 0.89f, 0.94f)
                lineToRelative(48.29f, 48.28f)
                arcToRelative(20f, 20f, 0f, false, false, 28.28f, 0f)
                lineToRelative(32.69f, -32.69f)
                arcTo(20f, 20f, 0f, false, false, 238.15f, 177.18f)
                close()
                moveTo(64.68f, 218.35f)
                lineToRelative(-27f, -27f)
                lineToRelative(11f, -11f)
                lineToRelative(27f, 27f)
                close()
                moveTo(116f, 158.75f)
                arcToRelative(19.85f, 19.85f, 0f, false, true, -5.86f, 14.14f)
                lineTo(92.68f, 190.35f)
                lineToRelative(-27f, -27f)
                lineToRelative(6.83f, -6.83f)
                arcToRelative(11.94f, 11.94f, 0f, false, false, 3f, -5f)
                lineToRelative(37f, -122.23f)
                arcToRelative(1.78f, 1.78f, 0f, false, true, 3.48f, 0.52f)
                close()
                moveToRelative(47.5f, 31.78f)
                lineToRelative(-17.64f, -17.64f)
                arcTo(19.85f, 19.85f, 0f, false, true, 140f, 158.75f)
                verticalLineToRelative(-129f)
                arcToRelative(1.78f, 1.78f, 0f, false, true, 3.48f, -0.52f)
                lineToRelative(37f, 122.23f)
                arcToRelative(11.94f, 11.94f, 0f, false, false, 3f, 5f)
                lineToRelative(7.6f, 7.6f)
                close()
                moveToRelative(27.82f, 27.82f)
                lineToRelative(-10.85f, -10.84f)
                lineToRelative(27.63f, -26.44f)
                lineToRelative(10.25f, 10.25f)
                close()
            }
        }.build()
        return _HandsPraying!!
    }

@Suppress("ObjectPropertyName")
private var _HandsPraying: ImageVector? = null
