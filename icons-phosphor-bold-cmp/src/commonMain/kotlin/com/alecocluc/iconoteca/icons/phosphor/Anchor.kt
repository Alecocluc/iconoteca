package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Anchor: ImageVector
    get() {
        if (_Anchor != null) {
            return _Anchor!!
        }
        _Anchor = ImageVector.Builder(
            name = "Anchor",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 132f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                arcToRelative(36f, 36f, 0f, false, true, -36f, 36f)
                arcToRelative(51.7f, 51.7f, 0f, false, false, -28f, 8.22f)
                verticalLineTo(132f)
                horizontalLineToRelative(28f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(140f)
                verticalLineTo(89.94f)
                arcToRelative(36f, 36f, 0f, true, false, -24f, 0f)
                verticalLineTo(108f)
                horizontalLineTo(88f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(28f)
                verticalLineToRelative(56.22f)
                arcTo(51.7f, 51.7f, 0f, false, false, 88f, 180f)
                arcToRelative(36f, 36f, 0f, false, true, -36f, -36f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                arcToRelative(60.07f, 60.07f, 0f, false, false, 60f, 60f)
                arcToRelative(28f, 28f, 0f, false, true, 28f, 28f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                arcToRelative(28f, 28f, 0f, false, true, 28f, -28f)
                arcToRelative(60.07f, 60.07f, 0f, false, false, 60f, -60f)
                arcTo(12f, 12f, 0f, false, false, 216f, 132f)
                close()
                moveTo(128f, 44f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, 12f)
                arcTo(12f, 12f, 0f, false, true, 128f, 44f)
                close()
            }
        }.build()
        return _Anchor!!
    }

@Suppress("ObjectPropertyName")
private var _Anchor: ImageVector? = null
