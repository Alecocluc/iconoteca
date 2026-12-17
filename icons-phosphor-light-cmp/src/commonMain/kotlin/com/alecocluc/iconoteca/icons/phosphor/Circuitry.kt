package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Circuitry: ImageVector
    get() {
        if (_Circuitry != null) {
            return _Circuitry!!
        }
        _Circuitry = ImageVector.Builder(
            name = "Circuitry",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 34f)
                horizontalLineTo(48f)
                arcTo(14f, 14f, 0f, false, false, 34f, 48f)
                verticalLineTo(208f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(208f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(48f)
                arcTo(14f, 14f, 0f, false, false, 208f, 34f)
                close()
                moveTo(88f, 158f)
                arcToRelative(10f, 10f, 0f, true, true, -10f, 10f)
                arcTo(10f, 10f, 0f, false, true, 88f, 158f)
                close()
                moveTo(46f, 208f)
                verticalLineTo(48f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(82f)
                verticalLineTo(146.84f)
                arcToRelative(22f, 22f, 0f, true, false, 12f, 0f)
                verticalLineTo(110.49f)
                lineToRelative(52f, 52f)
                verticalLineTo(210f)
                horizontalLineTo(48f)
                arcTo(2f, 2f, 0f, false, true, 46f, 208f)
                close()
                moveToRelative(164f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(158f)
                verticalLineTo(160f)
                arcToRelative(6f, 6f, 0f, false, false, -1.76f, -4.24f)
                lineTo(94f, 93.51f)
                verticalLineTo(46f)
                horizontalLineToRelative(36f)
                verticalLineTo(72f)
                arcToRelative(6f, 6f, 0f, false, false, 1.76f, 4.24f)
                lineToRelative(17f, 17f)
                arcToRelative(22f, 22f, 0f, true, false, 8.48f, -8.48f)
                lineTo(142f, 69.51f)
                verticalLineTo(46f)
                horizontalLineToRelative(66f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
                moveTo(168f, 94f)
                arcToRelative(10f, 10f, 0f, true, true, -10f, 10f)
                arcTo(10f, 10f, 0f, false, true, 168f, 94f)
                close()
            }
        }.build()
        return _Circuitry!!
    }

@Suppress("ObjectPropertyName")
private var _Circuitry: ImageVector? = null
