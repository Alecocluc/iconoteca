package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Barcode: ImageVector
    get() {
        if (_Barcode != null) {
            return _Barcode!!
        }
        _Barcode = ImageVector.Builder(
            name = "Barcode",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(230f, 48f)
                verticalLineTo(88f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(54f)
                horizontalLineTo(184f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(40f)
                arcTo(6f, 6f, 0f, false, true, 230f, 48f)
                close()
                moveTo(72f, 202f)
                horizontalLineTo(38f)
                verticalLineTo(168f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineToRelative(40f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 6f)
                horizontalLineTo(72f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveToRelative(152f, -40f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(34f)
                horizontalLineTo(184f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(40f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(168f)
                arcTo(6f, 6f, 0f, false, false, 224f, 162f)
                close()
                moveTo(32f, 94f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(54f)
                horizontalLineTo(72f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(32f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineTo(88f)
                arcTo(6f, 6f, 0f, false, false, 32f, 94f)
                close()
                moveTo(80f, 82f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(80f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(88f)
                arcTo(6f, 6f, 0f, false, false, 80f, 82f)
                close()
                moveToRelative(102f, 86f)
                verticalLineTo(88f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineToRelative(80f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                close()
                moveTo(144f, 82f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(80f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(88f)
                arcTo(6f, 6f, 0f, false, false, 144f, 82f)
                close()
                moveToRelative(-32f, 0f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(80f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(88f)
                arcTo(6f, 6f, 0f, false, false, 112f, 82f)
                close()
            }
        }.build()
        return _Barcode!!
    }

@Suppress("ObjectPropertyName")
private var _Barcode: ImageVector? = null
