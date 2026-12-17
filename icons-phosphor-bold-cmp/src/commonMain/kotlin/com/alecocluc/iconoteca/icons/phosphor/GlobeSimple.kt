package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.GlobeSimple: ImageVector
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
                moveTo(128f, 20f)
                arcTo(108f, 108f, 0f, true, false, 236f, 128f)
                arcTo(108.12f, 108.12f, 0f, false, false, 128f, 20f)
                close()
                moveToRelative(83.13f, 96f)
                horizontalLineTo(179.56f)
                arcToRelative(155.5f, 155.5f, 0f, false, false, -19.51f, -65.63f)
                arcTo(84.23f, 84.23f, 0f, false, true, 211.13f, 116f)
                close()
                moveTo(100.51f, 140f)
                horizontalLineToRelative(55f)
                curveToRelative(-2.25f, 26.69f, -12f, 51.46f, -27.49f, 69.85f)
                curveTo(112.46f, 191.46f, 102.76f, 166.69f, 100.51f, 140f)
                close()
                moveToRelative(0f, -24f)
                curveToRelative(2.25f, -26.69f, 11.95f, -51.46f, 27.49f, -69.85f)
                curveToRelative(15.54f, 18.39f, 25.24f, 43.16f, 27.49f, 69.85f)
                close()
                moveTo(96f, 50.37f)
                arcTo(155.5f, 155.5f, 0f, false, false, 76.44f, 116f)
                horizontalLineTo(44.87f)
                arcTo(84.23f, 84.23f, 0f, false, true, 96f, 50.37f)
                close()
                moveTo(44.87f, 140f)
                horizontalLineTo(76.44f)
                arcTo(155.5f, 155.5f, 0f, false, false, 96f, 205.63f)
                arcTo(84.23f, 84.23f, 0f, false, true, 44.87f, 140f)
                close()
                moveToRelative(115.18f, 65.63f)
                arcTo(155.5f, 155.5f, 0f, false, false, 179.56f, 140f)
                horizontalLineToRelative(31.57f)
                arcTo(84.23f, 84.23f, 0f, false, true, 160.05f, 205.63f)
                close()
            }
        }.build()
        return _GlobeSimple!!
    }

@Suppress("ObjectPropertyName")
private var _GlobeSimple: ImageVector? = null
