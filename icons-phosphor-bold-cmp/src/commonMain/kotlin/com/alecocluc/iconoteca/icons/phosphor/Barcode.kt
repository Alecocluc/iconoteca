package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Barcode: ImageVector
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
                moveTo(232f, 52f)
                verticalLineTo(92f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(64f)
                horizontalLineTo(180f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(40f)
                arcTo(12f, 12f, 0f, false, true, 232f, 52f)
                close()
                moveTo(76f, 192f)
                horizontalLineTo(48f)
                verticalLineTo(164f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineToRelative(40f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(76f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveToRelative(144f, -40f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(28f)
                horizontalLineTo(180f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(40f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(164f)
                arcTo(12f, 12f, 0f, false, false, 220f, 152f)
                close()
                moveTo(36f, 104f)
                arcTo(12f, 12f, 0f, false, false, 48f, 92f)
                verticalLineTo(64f)
                horizontalLineTo(76f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(36f)
                arcTo(12f, 12f, 0f, false, false, 24f, 52f)
                verticalLineTo(92f)
                arcTo(12f, 12f, 0f, false, false, 36f, 104f)
                close()
                moveTo(88f, 80f)
                arcTo(12f, 12f, 0f, false, false, 76f, 92f)
                verticalLineToRelative(72f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(92f)
                arcTo(12f, 12f, 0f, false, false, 88f, 80f)
                close()
                moveToRelative(92f, 84f)
                verticalLineTo(92f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineToRelative(72f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                close()
                moveTo(128f, 80f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(72f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(92f)
                arcTo(12f, 12f, 0f, false, false, 128f, 80f)
                close()
            }
        }.build()
        return _Barcode!!
    }

@Suppress("ObjectPropertyName")
private var _Barcode: ImageVector? = null
