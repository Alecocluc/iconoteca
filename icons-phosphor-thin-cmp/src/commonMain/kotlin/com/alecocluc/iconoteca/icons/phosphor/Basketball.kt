package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Basketball: ImageVector
    get() {
        if (_Basketball != null) {
            return _Basketball!!
        }
        _Basketball = ImageVector.Builder(
            name = "Basketball",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 28f)
                arcTo(100f, 100f, 0f, true, false, 228f, 128f)
                arcTo(100.11f, 100.11f, 0f, false, false, 128f, 28f)
                close()
                moveTo(60f, 66.07f)
                arcTo(91.22f, 91.22f, 0f, false, true, 83.9f, 124f)
                horizontalLineTo(36.09f)
                arcTo(91.7f, 91.7f, 0f, false, true, 60f, 66.07f)
                close()
                moveTo(132f, 124f)
                verticalLineTo(36.09f)
                arcToRelative(91.63f, 91.63f, 0f, false, true, 58.32f, 24.3f)
                arcTo(99.24f, 99.24f, 0f, false, false, 164.09f, 124f)
                close()
                moveToRelative(-8f, 0f)
                horizontalLineTo(91.91f)
                arcTo(99.24f, 99.24f, 0f, false, false, 65.68f, 60.39f)
                arcTo(91.63f, 91.63f, 0f, false, true, 124f, 36.09f)
                close()
                moveToRelative(-40.1f, 8f)
                arcTo(91.22f, 91.22f, 0f, false, true, 60f, 189.93f)
                arcTo(91.7f, 91.7f, 0f, false, true, 36.09f, 132f)
                close()
                moveToRelative(8f, 0f)
                horizontalLineTo(124f)
                verticalLineToRelative(87.91f)
                arcToRelative(91.63f, 91.63f, 0f, false, true, -58.32f, -24.3f)
                arcTo(99.24f, 99.24f, 0f, false, false, 91.91f, 132f)
                close()
                moveTo(132f, 132f)
                horizontalLineToRelative(32.09f)
                arcToRelative(99.24f, 99.24f, 0f, false, false, 26.23f, 63.61f)
                arcTo(91.63f, 91.63f, 0f, false, true, 132f, 219.91f)
                close()
                moveToRelative(40.1f, 0f)
                horizontalLineToRelative(47.81f)
                arcTo(91.7f, 91.7f, 0f, false, true, 196f, 189.93f)
                arcTo(91.22f, 91.22f, 0f, false, true, 172.1f, 132f)
                close()
                moveToRelative(0f, -8f)
                arcTo(91.22f, 91.22f, 0f, false, true, 196f, 66.07f)
                arcTo(91.7f, 91.7f, 0f, false, true, 219.91f, 124f)
                close()
            }
        }.build()
        return _Basketball!!
    }

@Suppress("ObjectPropertyName")
private var _Basketball: ImageVector? = null
