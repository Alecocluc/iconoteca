package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Scan: ImageVector
    get() {
        if (_Scan != null) {
            return _Scan!!
        }
        _Scan = ImageVector.Builder(
            name = "Scan",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220f, 40f)
                verticalLineTo(80f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(44f)
                horizontalLineTo(176f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(40f)
                arcTo(4f, 4f, 0f, false, true, 220f, 40f)
                close()
                moveTo(80f, 212f)
                horizontalLineTo(44f)
                verticalLineTo(176f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineToRelative(40f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineTo(80f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveToRelative(136f, -40f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(36f)
                horizontalLineTo(176f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(40f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(176f)
                arcTo(4f, 4f, 0f, false, false, 216f, 172f)
                close()
                moveTo(40f, 84f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(44f)
                horizontalLineTo(80f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineTo(80f)
                arcTo(4f, 4f, 0f, false, false, 40f, 84f)
                close()
                moveToRelative(128f, 96f)
                horizontalLineTo(88f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                verticalLineTo(88f)
                arcTo(12f, 12f, 0f, false, true, 88f, 76f)
                horizontalLineToRelative(80f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, 12f)
                verticalLineToRelative(80f)
                arcTo(12f, 12f, 0f, false, true, 168f, 180f)
                close()
                moveToRelative(4f, -92f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(80f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineToRelative(80f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                close()
            }
        }.build()
        return _Scan!!
    }

@Suppress("ObjectPropertyName")
private var _Scan: ImageVector? = null
