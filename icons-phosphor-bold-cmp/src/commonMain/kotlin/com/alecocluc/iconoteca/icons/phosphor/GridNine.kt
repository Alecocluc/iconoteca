package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.GridNine: ImageVector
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
                moveTo(216f, 44f)
                horizontalLineTo(40f)
                arcTo(20f, 20f, 0f, false, false, 20f, 64f)
                verticalLineTo(192f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(216f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(64f)
                arcTo(20f, 20f, 0f, false, false, 216f, 44f)
                close()
                moveTo(108f, 140f)
                verticalLineTo(116f)
                horizontalLineToRelative(40f)
                verticalLineToRelative(24f)
                close()
                moveToRelative(40f, 24f)
                verticalLineToRelative(24f)
                horizontalLineTo(108f)
                verticalLineTo(164f)
                close()
                moveTo(44f, 116f)
                horizontalLineTo(84f)
                verticalLineToRelative(24f)
                horizontalLineTo(44f)
                close()
                moveToRelative(64f, -24f)
                verticalLineTo(68f)
                horizontalLineToRelative(40f)
                verticalLineTo(92f)
                close()
                moveToRelative(64f, 24f)
                horizontalLineToRelative(40f)
                verticalLineToRelative(24f)
                horizontalLineTo(172f)
                close()
                moveToRelative(40f, -24f)
                horizontalLineTo(172f)
                verticalLineTo(68f)
                horizontalLineToRelative(40f)
                close()
                moveTo(84f, 68f)
                verticalLineTo(92f)
                horizontalLineTo(44f)
                verticalLineTo(68f)
                close()
                moveTo(44f, 164f)
                horizontalLineTo(84f)
                verticalLineToRelative(24f)
                horizontalLineTo(44f)
                close()
                moveToRelative(128f, 24f)
                verticalLineTo(164f)
                horizontalLineToRelative(40f)
                verticalLineToRelative(24f)
                close()
            }
        }.build()
        return _GridNine!!
    }

@Suppress("ObjectPropertyName")
private var _GridNine: ImageVector? = null
