package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Binoculars: ImageVector
    get() {
        if (_Binoculars != null) {
            return _Binoculars!!
        }
        _Binoculars = ImageVector.Builder(
            name = "Binoculars",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(231.22f, 148.09f)
                lineTo(189.6f, 53.41f)
                arcToRelative(3.94f, 3.94f, 0f, false, false, -0.83f, -1.22f)
                arcToRelative(28f, 28f, 0f, false, false, -39.6f, 0f)
                arcTo(4f, 4f, 0f, false, false, 148f, 55f)
                verticalLineTo(84f)
                horizontalLineTo(108f)
                verticalLineTo(55f)
                arcToRelative(4f, 4f, 0f, false, false, -1.17f, -2.83f)
                arcToRelative(28f, 28f, 0f, false, false, -39.6f, 0f)
                arcToRelative(3.94f, 3.94f, 0f, false, false, -0.83f, 1.22f)
                lineTo(24.78f, 148.09f)
                arcTo(44f, 44f, 0f, true, false, 108f, 168f)
                verticalLineTo(92f)
                horizontalLineToRelative(40f)
                verticalLineToRelative(76f)
                arcToRelative(44f, 44f, 0f, true, false, 83.22f, -19.91f)
                close()
                moveTo(64f, 204f)
                arcToRelative(36f, 36f, 0f, true, true, 36f, -36f)
                arcTo(36f, 36f, 0f, false, true, 64f, 204f)
                close()
                moveToRelative(0f, -80f)
                arcToRelative(43.78f, 43.78f, 0f, false, false, -22.66f, 6.3f)
                lineTo(73.4f, 57.35f)
                arcToRelative(20f, 20f, 0f, false, true, 26.6f, -0.59f)
                verticalLineToRelative(86f)
                arcTo(44f, 44f, 0f, false, false, 64f, 124f)
                close()
                moveToRelative(92f, -67.23f)
                arcToRelative(20f, 20f, 0f, false, true, 26.6f, 0.59f)
                lineToRelative(32.06f, 72.94f)
                arcTo(43.92f, 43.92f, 0f, false, false, 156f, 142.74f)
                close()
                moveTo(192f, 204f)
                arcToRelative(36f, 36f, 0f, true, true, 36f, -36f)
                arcTo(36f, 36f, 0f, false, true, 192f, 204f)
                close()
            }
        }.build()
        return _Binoculars!!
    }

@Suppress("ObjectPropertyName")
private var _Binoculars: ImageVector? = null
