package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.DropHalfBottom: ImageVector
    get() {
        if (_DropHalfBottom != null) {
            return _DropHalfBottom!!
        }
        _DropHalfBottom = ImageVector.Builder(
            name = "DropHalfBottom",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(171f, 50.37f)
                arcToRelative(250.18f, 250.18f, 0f, false, false, -40.73f, -37.65f)
                arcToRelative(4f, 4f, 0f, false, false, -4.58f, 0f)
                arcTo(250.18f, 250.18f, 0f, false, false, 85f, 50.37f)
                curveTo(58.17f, 81.21f, 44f, 113.58f, 44f, 144f)
                arcToRelative(84f, 84f, 0f, false, false, 168f, 0f)
                curveTo(212f, 113.58f, 197.83f, 81.21f, 171f, 50.37f)
                close()
                moveTo(189.91f, 188f)
                horizontalLineTo(66.09f)
                arcToRelative(75.63f, 75.63f, 0f, false, true, -11.4f, -24f)
                horizontalLineTo(201.31f)
                arcTo(75.63f, 75.63f, 0f, false, true, 189.91f, 188f)
                close()
                moveTo(53f, 156f)
                arcToRelative(75.41f, 75.41f, 0f, false, true, -1f, -12f)
                arcToRelative(93.38f, 93.38f, 0f, false, true, 0.79f, -12f)
                horizontalLineTo(203.21f)
                arcToRelative(93.38f, 93.38f, 0f, false, true, 0.79f, 12f)
                arcToRelative(75.41f, 75.41f, 0f, false, true, -1f, 12f)
                close()
                moveTo(90.9f, 55.77f)
                arcTo(254f, 254f, 0f, false, true, 128f, 21f)
                arcToRelative(254f, 254f, 0f, false, true, 37.1f, 34.81f)
                curveToRelative(14.37f, 16.55f, 31f, 40.61f, 36.77f, 68.23f)
                horizontalLineTo(54.13f)
                curveTo(59.93f, 96.38f, 76.53f, 72.32f, 90.9f, 55.77f)
                close()
                moveTo(128f, 220f)
                arcToRelative(75.77f, 75.77f, 0f, false, true, -55.35f, -24f)
                horizontalLineToRelative(110.7f)
                arcTo(75.77f, 75.77f, 0f, false, true, 128f, 220f)
                close()
            }
        }.build()
        return _DropHalfBottom!!
    }

@Suppress("ObjectPropertyName")
private var _DropHalfBottom: ImageVector? = null
