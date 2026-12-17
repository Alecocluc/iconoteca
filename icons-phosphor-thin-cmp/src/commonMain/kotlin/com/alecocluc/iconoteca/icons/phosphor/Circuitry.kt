package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Circuitry: ImageVector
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
                moveTo(208f, 36f)
                horizontalLineTo(48f)
                arcTo(12f, 12f, 0f, false, false, 36f, 48f)
                verticalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(48f)
                arcTo(12f, 12f, 0f, false, false, 208f, 36f)
                close()
                moveTo(88f, 156f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, 12f)
                arcTo(12f, 12f, 0f, false, true, 88f, 156f)
                close()
                moveTo(44f, 208f)
                verticalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(84f)
                verticalLineTo(148.4f)
                arcToRelative(20f, 20f, 0f, true, false, 8f, 0f)
                verticalLineTo(105.66f)
                lineToRelative(56f, 56f)
                verticalLineTo(212f)
                horizontalLineTo(48f)
                arcTo(4f, 4f, 0f, false, true, 44f, 208f)
                close()
                moveToRelative(168f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(156f)
                verticalLineTo(160f)
                arcToRelative(4f, 4f, 0f, false, false, -1.17f, -2.83f)
                lineTo(92f, 94.34f)
                verticalLineTo(44f)
                horizontalLineToRelative(40f)
                verticalLineTo(72f)
                arcToRelative(4f, 4f, 0f, false, false, 1.17f, 2.83f)
                lineTo(151.33f, 93f)
                arcTo(20f, 20f, 0f, true, false, 157f, 87.33f)
                lineToRelative(-17f, -17f)
                verticalLineTo(44f)
                horizontalLineToRelative(68f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
                moveTo(168f, 92f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, 12f)
                arcTo(12f, 12f, 0f, false, true, 168f, 92f)
                close()
            }
        }.build()
        return _Circuitry!!
    }

@Suppress("ObjectPropertyName")
private var _Circuitry: ImageVector? = null
