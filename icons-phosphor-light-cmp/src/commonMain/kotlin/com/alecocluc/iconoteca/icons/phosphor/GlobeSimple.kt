package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.GlobeSimple: ImageVector
    get() {
        if (_GlobeSimple != null) {
            return _GlobeSimple!!
        }
        _GlobeSimple = ImageVector.Builder(
            name = "GlobeSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 26f)
                arcTo(102f, 102f, 0f, true, false, 230f, 128f)
                arcTo(102.12f, 102.12f, 0f, false, false, 128f, 26f)
                close()
                moveToRelative(89.8f, 96f)
                horizontalLineTo(173.88f)
                curveToRelative(-1.15f, -30.72f, -11.09f, -59.83f, -27.94f, -82.2f)
                arcTo(90.18f, 90.18f, 0f, false, true, 217.8f, 122f)
                close()
                moveTo(128f, 218f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -1.32f, -0.59f)
                curveToRelative(-19.56f, -21.07f, -31.26f, -51.2f, -32.56f, -83.41f)
                horizontalLineToRelative(67.75f)
                curveToRelative(-1.29f, 32.21f, -13f, 62.34f, -32.55f, 83.41f)
                arcTo(1.75f, 1.75f, 0f, false, true, 128f, 218f)
                close()
                moveTo(94.12f, 122f)
                curveToRelative(1.3f, -32.21f, 13f, -62.34f, 32.56f, -83.41f)
                arcToRelative(1.77f, 1.77f, 0f, false, true, 2.64f, 0f)
                curveToRelative(19.56f, 21.07f, 31.26f, 51.2f, 32.55f, 83.41f)
                close()
                moveToRelative(15.94f, -82.2f)
                curveTo(93.21f, 62.17f, 83.27f, 91.28f, 82.12f, 122f)
                horizontalLineTo(38.2f)
                arcTo(90.18f, 90.18f, 0f, false, true, 110.06f, 39.8f)
                close()
                moveTo(38.2f, 134f)
                horizontalLineTo(82.12f)
                curveToRelative(1.15f, 30.72f, 11.09f, 59.83f, 27.94f, 82.2f)
                arcTo(90.18f, 90.18f, 0f, false, true, 38.2f, 134f)
                close()
                moveToRelative(107.74f, 82.2f)
                curveToRelative(16.85f, -22.37f, 26.79f, -51.48f, 27.94f, -82.2f)
                horizontalLineTo(217.8f)
                arcTo(90.18f, 90.18f, 0f, false, true, 145.94f, 216.2f)
                close()
            }
        }.build()
        return _GlobeSimple!!
    }

@Suppress("ObjectPropertyName")
private var _GlobeSimple: ImageVector? = null
