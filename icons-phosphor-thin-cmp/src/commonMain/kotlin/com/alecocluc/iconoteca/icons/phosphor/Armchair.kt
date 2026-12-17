package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Armchair: ImageVector
    get() {
        if (_Armchair != null) {
            return _Armchair!!
        }
        _Armchair = ImageVector.Builder(
            name = "Armchair",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(212f, 92.23f)
                verticalLineTo(72f)
                arcToRelative(36f, 36f, 0f, false, false, -36f, -36f)
                horizontalLineTo(80f)
                arcTo(36f, 36f, 0f, false, false, 44f, 72f)
                verticalLineTo(92.23f)
                arcToRelative(36f, 36f, 0f, false, false, 0f, 71.55f)
                verticalLineTo(200f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(200f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(163.78f)
                arcToRelative(36f, 36f, 0f, false, false, 0f, -71.55f)
                close()
                moveTo(80f, 44f)
                horizontalLineToRelative(96f)
                arcToRelative(28f, 28f, 0f, false, true, 28f, 28f)
                verticalLineTo(92.23f)
                arcTo(36f, 36f, 0f, false, false, 172f, 128f)
                verticalLineToRelative(4f)
                horizontalLineTo(84f)
                verticalLineToRelative(-4f)
                arcTo(36f, 36f, 0f, false, false, 52f, 92.23f)
                verticalLineTo(72f)
                arcTo(28f, 28f, 0f, false, true, 80f, 44f)
                close()
                moveTo(208.3f, 156f)
                horizontalLineTo(208f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(40f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(160f)
                horizontalLineToRelative(0f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineToRelative(-0.3f)
                arcTo(28f, 28f, 0f, true, true, 76f, 128f)
                verticalLineToRelative(40f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(140f)
                horizontalLineToRelative(88f)
                verticalLineToRelative(28f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(128f)
                arcToRelative(28f, 28f, 0f, true, true, 28.3f, 28f)
                close()
            }
        }.build()
        return _Armchair!!
    }

@Suppress("ObjectPropertyName")
private var _Armchair: ImageVector? = null
