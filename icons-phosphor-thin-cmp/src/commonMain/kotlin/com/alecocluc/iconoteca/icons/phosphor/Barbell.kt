package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Barbell: ImageVector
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
                moveTo(248f, 124f)
                horizontalLineTo(236f)
                verticalLineTo(88f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                horizontalLineTo(204f)
                verticalLineTo(64f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                horizontalLineTo(168f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(60f)
                horizontalLineTo(100f)
                verticalLineTo(64f)
                arcTo(12f, 12f, 0f, false, false, 88f, 52f)
                horizontalLineTo(64f)
                arcTo(12f, 12f, 0f, false, false, 52f, 64f)
                verticalLineTo(76f)
                horizontalLineTo(32f)
                arcTo(12f, 12f, 0f, false, false, 20f, 88f)
                verticalLineToRelative(36f)
                horizontalLineTo(8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineTo(20f)
                verticalLineToRelative(36f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(52f)
                verticalLineToRelative(12f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(88f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(132f)
                horizontalLineToRelative(56f)
                verticalLineToRelative(60f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineToRelative(24f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(180f)
                horizontalLineToRelative(20f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(132f)
                horizontalLineToRelative(12f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveTo(32f, 172f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(52f)
                verticalLineToRelative(88f)
                close()
                moveToRelative(60f, 20f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(64f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(64f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
                moveToRelative(104f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(168f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(64f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(24f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
                moveToRelative(32f, -24f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(204f)
                verticalLineTo(84f)
                horizontalLineToRelative(20f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
            }
        }.build()
        return _Barbell!!
    }

@Suppress("ObjectPropertyName")
private var _Barbell: ImageVector? = null
