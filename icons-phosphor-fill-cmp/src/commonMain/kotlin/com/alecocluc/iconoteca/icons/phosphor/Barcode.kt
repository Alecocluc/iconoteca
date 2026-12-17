package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Barcode: ImageVector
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
                moveTo(224f, 40f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineTo(208f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineTo(224f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(48f)
                arcTo(8f, 8f, 0f, false, false, 224f, 40f)
                close()
                moveTo(40f, 64f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(56f)
                verticalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                close()
                moveTo(80f, 200f)
                horizontalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(160f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(24f)
                horizontalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                close()
                moveToRelative(24f, -48f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(104f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
                moveToRelative(32f, 0f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(104f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
                moveToRelative(24f, 8f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(104f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(48f)
                arcTo(8f, 8f, 0f, false, true, 160f, 160f)
                close()
                moveToRelative(56f, 32f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(176f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(24f)
                verticalLineTo(160f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
                moveToRelative(0f, -96f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(72f)
                horizontalLineTo(176f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                close()
            }
        }.build()
        return _Barcode!!
    }

@Suppress("ObjectPropertyName")
private var _Barcode: ImageVector? = null
