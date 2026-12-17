package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.GridNine: ImageVector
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
                moveTo(84f, 52f)
                verticalLineTo(92f)
                horizontalLineTo(28f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(64f)
                arcTo(16f, 16f, 0f, false, true, 40f, 48f)
                horizontalLineTo(80f)
                arcTo(4f, 4f, 0f, false, true, 84f, 52f)
                close()
                moveToRelative(16f, 152f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineToRelative(48f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(164f)
                horizontalLineTo(100f)
                close()
                moveTo(24f, 168f)
                verticalLineToRelative(24f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(80f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(164f)
                horizontalLineTo(28f)
                arcTo(4f, 4f, 0f, false, false, 24f, 168f)
                close()
                moveToRelative(0f, -56f)
                verticalLineToRelative(32f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineTo(84f)
                verticalLineTo(108f)
                horizontalLineTo(28f)
                arcTo(4f, 4f, 0f, false, false, 24f, 112f)
                close()
                moveTo(152f, 48f)
                horizontalLineTo(104f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineTo(92f)
                horizontalLineToRelative(56f)
                verticalLineTo(52f)
                arcTo(4f, 4f, 0f, false, false, 152f, 48f)
                close()
                moveToRelative(76f, 60f)
                horizontalLineTo(172f)
                verticalLineToRelative(40f)
                horizontalLineToRelative(56f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(112f)
                arcTo(4f, 4f, 0f, false, false, 228f, 108f)
                close()
                moveTo(100f, 148f)
                horizontalLineToRelative(56f)
                verticalLineTo(108f)
                horizontalLineTo(100f)
                close()
                moveTo(216f, 48f)
                horizontalLineTo(176f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineTo(92f)
                horizontalLineToRelative(56f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(64f)
                arcTo(16f, 16f, 0f, false, false, 216f, 48f)
                close()
                moveToRelative(12f, 116f)
                horizontalLineTo(172f)
                verticalLineToRelative(40f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineToRelative(40f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(168f)
                arcTo(4f, 4f, 0f, false, false, 228f, 164f)
                close()
            }
        }.build()
        return _GridNine!!
    }

@Suppress("ObjectPropertyName")
private var _GridNine: ImageVector? = null
