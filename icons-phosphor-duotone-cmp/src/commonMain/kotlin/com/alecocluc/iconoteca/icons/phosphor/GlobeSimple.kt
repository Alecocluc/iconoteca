package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.GlobeSimple: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 128f)
                arcToRelative(96f, 96f, 0f, true, true, -96f, -96f)
                arcTo(96f, 96f, 0f, false, true, 224f, 128f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 24f)
                arcTo(104f, 104f, 0f, true, false, 232f, 128f)
                arcTo(104.11f, 104.11f, 0f, false, false, 128f, 24f)
                close()
                moveToRelative(87.63f, 96f)
                horizontalLineTo(175.8f)
                curveToRelative(-1.41f, -28.46f, -10.27f, -55.47f, -25.12f, -77f)
                arcTo(88.2f, 88.2f, 0f, false, true, 215.63f, 120f)
                close()
                moveTo(96.23f, 136f)
                horizontalLineToRelative(63.54f)
                curveToRelative(-1.68f, 30.87f, -13f, 59.62f, -31.77f, 79.89f)
                curveTo(109.27f, 195.62f, 97.91f, 166.87f, 96.23f, 136f)
                close()
                moveToRelative(0f, -16f)
                curveToRelative(1.68f, -30.87f, 13f, -59.62f, 31.77f, -79.89f)
                curveToRelative(18.73f, 20.27f, 30.09f, 49f, 31.77f, 79.89f)
                close()
                moveToRelative(9.09f, -77f)
                curveTo(90.47f, 64.53f, 81.61f, 91.54f, 80.2f, 120f)
                horizontalLineTo(40.37f)
                arcTo(88.2f, 88.2f, 0f, false, true, 105.32f, 43f)
                close()
                moveTo(40.37f, 136f)
                horizontalLineTo(80.2f)
                curveToRelative(1.41f, 28.46f, 10.27f, 55.47f, 25.12f, 77f)
                arcTo(88.2f, 88.2f, 0f, false, true, 40.37f, 136f)
                close()
                moveToRelative(110.31f, 77f)
                curveToRelative(14.85f, -21.56f, 23.71f, -48.57f, 25.12f, -77f)
                horizontalLineToRelative(39.83f)
                arcTo(88.2f, 88.2f, 0f, false, true, 150.68f, 213f)
                close()
            }
        }.build()
        return _GlobeSimple!!
    }

@Suppress("ObjectPropertyName")
private var _GlobeSimple: ImageVector? = null
