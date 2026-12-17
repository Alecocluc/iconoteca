package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.GridNine: ImageVector
    get() {
        if (_GridNine != null) {
            return _GridNine!!
        }
        _GridNine = ImageVector.Builder(
            name = "GridNine",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 52f)
                horizontalLineTo(40f)
                arcTo(12f, 12f, 0f, false, false, 28f, 64f)
                verticalLineTo(192f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(216f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(64f)
                arcTo(12f, 12f, 0f, false, false, 216f, 52f)
                close()
                moveTo(100f, 148f)
                verticalLineTo(108f)
                horizontalLineToRelative(56f)
                verticalLineToRelative(40f)
                close()
                moveToRelative(56f, 8f)
                verticalLineToRelative(40f)
                horizontalLineTo(100f)
                verticalLineTo(156f)
                close()
                moveTo(36f, 108f)
                horizontalLineTo(92f)
                verticalLineToRelative(40f)
                horizontalLineTo(36f)
                close()
                moveToRelative(64f, -8f)
                verticalLineTo(60f)
                horizontalLineToRelative(56f)
                verticalLineToRelative(40f)
                close()
                moveToRelative(64f, 8f)
                horizontalLineToRelative(56f)
                verticalLineToRelative(40f)
                horizontalLineTo(164f)
                close()
                moveToRelative(56f, -44f)
                verticalLineToRelative(36f)
                horizontalLineTo(164f)
                verticalLineTo(60f)
                horizontalLineToRelative(52f)
                arcTo(4f, 4f, 0f, false, true, 220f, 64f)
                close()
                moveTo(40f, 60f)
                horizontalLineTo(92f)
                verticalLineToRelative(40f)
                horizontalLineTo(36f)
                verticalLineTo(64f)
                arcTo(4f, 4f, 0f, false, true, 40f, 60f)
                close()
                moveTo(36f, 192f)
                verticalLineTo(156f)
                horizontalLineTo(92f)
                verticalLineToRelative(40f)
                horizontalLineTo(40f)
                arcTo(4f, 4f, 0f, false, true, 36f, 192f)
                close()
                moveToRelative(180f, 4f)
                horizontalLineTo(164f)
                verticalLineTo(156f)
                horizontalLineToRelative(56f)
                verticalLineToRelative(36f)
                arcTo(4f, 4f, 0f, false, true, 216f, 196f)
                close()
            }
        }.build()
        return _GridNine!!
    }

@Suppress("ObjectPropertyName")
private var _GridNine: ImageVector? = null
