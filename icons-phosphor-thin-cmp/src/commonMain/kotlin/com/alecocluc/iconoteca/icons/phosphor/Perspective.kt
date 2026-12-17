package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Perspective: ImageVector
    get() {
        if (_Perspective != null) {
            return _Perspective!!
        }
        _Perspective = ImageVector.Builder(
            name = "Perspective",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 124f)
                horizontalLineTo(220f)
                verticalLineTo(48f)
                arcToRelative(12f, 12f, 0f, false, false, -14.15f, -11.81f)
                lineToRelative(-160f, 29.1f)
                arcTo(12f, 12f, 0f, false, false, 36f, 77.09f)
                verticalLineTo(124f)
                horizontalLineTo(16f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineTo(36f)
                verticalLineToRelative(46.91f)
                arcToRelative(12f, 12f, 0f, false, false, 9.85f, 11.8f)
                lineToRelative(160f, 29.09f)
                arcToRelative(11.28f, 11.28f, 0f, false, false, 2.16f, 0.2f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(132f)
                horizontalLineToRelative(20f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveTo(44f, 77.09f)
                arcToRelative(4f, 4f, 0f, false, true, 3.28f, -3.93f)
                lineToRelative(160f, -29.09f)
                arcTo(4f, 4f, 0f, false, true, 212f, 48f)
                verticalLineToRelative(76f)
                horizontalLineTo(44f)
                close()
                moveTo(212f, 208f)
                arcToRelative(4f, 4f, 0f, false, true, -4.72f, 3.93f)
                lineToRelative(-160f, -29.09f)
                arcTo(4f, 4f, 0f, false, true, 44f, 178.91f)
                verticalLineTo(132f)
                horizontalLineTo(212f)
                close()
            }
        }.build()
        return _Perspective!!
    }

@Suppress("ObjectPropertyName")
private var _Perspective: ImageVector? = null
