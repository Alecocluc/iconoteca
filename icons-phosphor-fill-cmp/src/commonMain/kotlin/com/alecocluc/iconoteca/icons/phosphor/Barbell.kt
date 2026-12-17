package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Barbell: ImageVector
    get() {
        if (_Barbell != null) {
            return _Barbell!!
        }
        _Barbell = ImageVector.Builder(
            name = "Barbell",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 64f)
                verticalLineTo(192f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(168f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(136f)
                horizontalLineTo(104f)
                verticalLineToRelative(56f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(72f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(64f)
                arcTo(16f, 16f, 0f, false, true, 72f, 48f)
                horizontalLineTo(88f)
                arcToRelative(16f, 16f, 0f, false, true, 16f, 16f)
                verticalLineToRelative(56f)
                horizontalLineToRelative(48f)
                verticalLineTo(64f)
                arcToRelative(16f, 16f, 0f, false, true, 16f, -16f)
                horizontalLineToRelative(16f)
                arcTo(16f, 16f, 0f, false, true, 200f, 64f)
                close()
                moveTo(36f, 72f)
                horizontalLineTo(32f)
                arcTo(16f, 16f, 0f, false, false, 16f, 88f)
                verticalLineToRelative(32f)
                horizontalLineTo(8.27f)
                arcTo(8.18f, 8.18f, 0f, false, false, 0f, 127.47f)
                arcTo(8f, 8f, 0f, false, false, 8f, 136f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(32f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineToRelative(4f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(76f)
                arcTo(4f, 4f, 0f, false, false, 36f, 72f)
                close()
                moveToRelative(220f, 55.47f)
                arcToRelative(8.18f, 8.18f, 0f, false, false, -8.25f, -7.47f)
                horizontalLineTo(240f)
                verticalLineTo(88f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, -16f)
                horizontalLineToRelative(-4f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineTo(180f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineToRelative(4f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(136f)
                horizontalLineToRelative(8f)
                arcTo(8f, 8f, 0f, false, false, 256f, 127.47f)
                close()
            }
        }.build()
        return _Barbell!!
    }

@Suppress("ObjectPropertyName")
private var _Barbell: ImageVector? = null
