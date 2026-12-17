package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.BellSimpleSlash: ImageVector
    get() {
        if (_BellSimpleSlash != null) {
            return _BellSimpleSlash!!
        }
        _BellSimpleSlash = ImageVector.Builder(
            name = "BellSimpleSlash",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(71.75f, 60.18f)
                horizontalLineToRelative(0f)
                lineTo(51f, 37.31f)
                arcTo(4f, 4f, 0f, false, false, 45f, 42.69f)
                lineTo(63.8f, 63.32f)
                arcTo(75.52f, 75.52f, 0f, false, false, 52f, 104f)
                curveToRelative(0f, 36.13f, -8.58f, 64f, -14.36f, 73.95f)
                arcTo(12f, 12f, 0f, false, false, 48f, 196f)
                horizontalLineTo(184.41f)
                lineTo(205f, 218.69f)
                arcToRelative(4f, 4f, 0f, true, false, 5.92f, -5.38f)
                close()
                moveTo(48f, 188f)
                arcToRelative(3.89f, 3.89f, 0f, false, true, -3.43f, -2f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -4f)
                curveTo(52f, 169.17f, 60f, 139.32f, 60f, 104f)
                arcToRelative(67.58f, 67.58f, 0f, false, true, 9.4f, -34.51f)
                lineTo(177.14f, 188f)
                close()
                moveToRelative(116f, 36f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(64f)
                arcTo(4f, 4f, 0f, false, true, 164f, 224f)
                close()
                moveToRelative(48.53f, -48.48f)
                arcToRelative(3.94f, 3.94f, 0f, false, true, -1.46f, 0.28f)
                arcToRelative(4f, 4f, 0f, false, true, -3.72f, -2.54f)
                curveTo(200.24f, 155.17f, 196f, 129.28f, 196f, 104f)
                arcTo(68f, 68f, 0f, false, false, 94.46f, 44.83f)
                arcToRelative(4f, 4f, 0f, true, true, -4f, -6.95f)
                arcTo(76f, 76f, 0f, false, true, 204f, 104f)
                curveToRelative(0f, 36.05f, 8.26f, 59.89f, 10.79f, 66.34f)
                arcTo(4f, 4f, 0f, false, true, 212.53f, 175.52f)
                close()
            }
        }.build()
        return _BellSimpleSlash!!
    }

@Suppress("ObjectPropertyName")
private var _BellSimpleSlash: ImageVector? = null
