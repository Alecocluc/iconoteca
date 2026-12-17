package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Virus: ImageVector
    get() {
        if (_Virus != null) {
            return _Virus!!
        }
        _Virus = ImageVector.Builder(
            name = "Virus",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(132f, 108f)
                arcToRelative(24f, 24f, 0f, true, false, -24f, 24f)
                arcTo(24f, 24f, 0f, false, false, 132f, 108f)
                close()
                moveToRelative(-24f, 16f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 108f, 124f)
                close()
                moveToRelative(80f, 4f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 188f, 128f)
                close()
                moveToRelative(-48f, 48f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 140f, 176f)
                close()
                moveToRelative(100f, -52f)
                horizontalLineTo(219.91f)
                arcToRelative(91.64f, 91.64f, 0f, false, false, -24.12f, -58.13f)
                lineToRelative(15f, -15f)
                arcToRelative(4f, 4f, 0f, true, false, -5.66f, -5.66f)
                lineToRelative(-15f, 15f)
                arcTo(91.64f, 91.64f, 0f, false, false, 132f, 36.09f)
                verticalLineTo(16f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineTo(36.09f)
                arcTo(91.64f, 91.64f, 0f, false, false, 65.87f, 60.21f)
                lineToRelative(-15f, -15f)
                arcToRelative(4f, 4f, 0f, false, false, -5.66f, 5.66f)
                lineToRelative(15f, 15f)
                arcTo(91.64f, 91.64f, 0f, false, false, 36.09f, 124f)
                horizontalLineTo(16f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineTo(36.09f)
                arcToRelative(91.64f, 91.64f, 0f, false, false, 24.12f, 58.13f)
                lineToRelative(-15f, 15f)
                arcToRelative(4f, 4f, 0f, false, false, 5.66f, 5.66f)
                lineToRelative(15f, -15f)
                arcTo(91.64f, 91.64f, 0f, false, false, 124f, 219.91f)
                verticalLineTo(240f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(219.91f)
                arcToRelative(91.64f, 91.64f, 0f, false, false, 58.13f, -24.12f)
                lineToRelative(15f, 15f)
                arcToRelative(4f, 4f, 0f, false, false, 5.66f, -5.66f)
                lineToRelative(-15f, -15f)
                arcTo(91.64f, 91.64f, 0f, false, false, 219.91f, 132f)
                horizontalLineTo(240f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveTo(128f, 212f)
                arcToRelative(84f, 84f, 0f, true, true, 84f, -84f)
                arcTo(84.09f, 84.09f, 0f, false, true, 128f, 212f)
                close()
            }
        }.build()
        return _Virus!!
    }

@Suppress("ObjectPropertyName")
private var _Virus: ImageVector? = null
