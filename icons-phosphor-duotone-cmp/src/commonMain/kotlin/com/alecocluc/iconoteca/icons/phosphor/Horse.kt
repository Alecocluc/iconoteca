package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Horse: ImageVector
    get() {
        if (_Horse != null) {
            return _Horse!!
        }
        _Horse = ImageVector.Builder(
            name = "Horse",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 129.37f)
                curveToRelative(-0.72f, 51.48f, -42.57f, 93.59f, -94.05f, 94.61f)
                arcToRelative(98.08f, 98.08f, 0f, false, true, -37.81f, -6.66f)
                lineTo(128f, 168f)
                horizontalLineToRelative(0f)
                curveToRelative(-26.64f, -16f, -57.23f, -11.3f, -74.7f, -8.34f)
                arcTo(24f, 24f, 0f, false, true, 29.79f, 150f)
                lineTo(16f, 128f)
                lineTo(120f, 64f)
                verticalLineTo(32f)
                horizontalLineToRelative(8f)
                arcTo(96f, 96f, 0f, false, true, 224f, 129.37f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(136f, 100f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 136f, 100f)
                close()
                moveToRelative(96f, 29.48f)
                arcTo(104.29f, 104.29f, 0f, false, true, 130.1f, 232f)
                lineToRelative(-2.17f, 0f)
                arcToRelative(103.32f, 103.32f, 0f, false, true, -69.26f, -26f)
                arcTo(8f, 8f, 0f, true, true, 69.34f, 194f)
                arcToRelative(84.71f, 84.71f, 0f, false, false, 20.1f, 13.37f)
                lineTo(116f, 170.84f)
                curveToRelative(-22.78f, -9.83f, -47.47f, -5.65f, -61.4f, -3.29f)
                arcTo(31.84f, 31.84f, 0f, false, true, 23.3f, 154.72f)
                lineToRelative(-0.3f, -0.43f)
                lineToRelative(-13.78f, -22f)
                arcToRelative(8f, 8f, 0f, false, true, 2.59f, -11.05f)
                lineTo(112f, 59.53f)
                verticalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(8f)
                arcTo(104f, 104f, 0f, false, true, 232f, 129.48f)
                close()
                moveToRelative(-16f, -0.22f)
                arcTo(88f, 88f, 0f, false, false, 128f, 40f)
                verticalLineTo(64f)
                arcToRelative(8f, 8f, 0f, false, true, -3.81f, 6.81f)
                lineTo(27.06f, 130.59f)
                lineToRelative(9.36f, 15f)
                arcTo(15.92f, 15.92f, 0f, false, false, 52f, 151.77f)
                curveToRelative(16f, -2.7f, 48.77f, -8.24f, 78.07f, 8.18f)
                arcTo(40.06f, 40.06f, 0f, false, false, 168f, 120f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                arcToRelative(56.07f, 56.07f, 0f, false, true, -51.8f, 55.83f)
                lineToRelative(-27.11f, 37.28f)
                arcTo(90.89f, 90.89f, 0f, false, false, 129.78f, 216f)
                arcTo(88.29f, 88.29f, 0f, false, false, 216f, 129.26f)
                close()
            }
        }.build()
        return _Horse!!
    }

@Suppress("ObjectPropertyName")
private var _Horse: ImageVector? = null
