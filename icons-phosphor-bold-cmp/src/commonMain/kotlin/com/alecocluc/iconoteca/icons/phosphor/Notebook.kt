package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Notebook: ImageVector
    get() {
        if (_Notebook != null) {
            return _Notebook!!
        }
        _Notebook = ImageVector.Builder(
            name = "Notebook",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(108f, 108f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, -12f)
                horizontalLineToRelative(56f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(120f)
                arcTo(12f, 12f, 0f, false, true, 108f, 108f)
                close()
                moveToRelative(68f, 28f)
                horizontalLineTo(120f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(56f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveToRelative(52f, -88f)
                verticalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, 20f)
                horizontalLineTo(48f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, -20f)
                verticalLineTo(48f)
                arcTo(20f, 20f, 0f, false, true, 48f, 28f)
                horizontalLineTo(208f)
                arcTo(20f, 20f, 0f, false, true, 228f, 48f)
                close()
                moveTo(52f, 204f)
                horizontalLineTo(68f)
                verticalLineTo(52f)
                horizontalLineTo(52f)
                close()
                moveTo(204f, 52f)
                horizontalLineTo(92f)
                verticalLineTo(204f)
                horizontalLineTo(204f)
                close()
            }
        }.build()
        return _Notebook!!
    }

@Suppress("ObjectPropertyName")
private var _Notebook: ImageVector? = null
