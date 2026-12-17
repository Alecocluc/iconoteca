package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.TreeStructure: ImageVector
    get() {
        if (_TreeStructure != null) {
            return _TreeStructure!!
        }
        _TreeStructure = ImageVector.Builder(
            name = "TreeStructure",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(168f, 108f)
                horizontalLineToRelative(48f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(48f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                horizontalLineTo(168f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineTo(68f)
                horizontalLineTo(144f)
                arcToRelative(28f, 28f, 0f, false, false, -28f, 28f)
                verticalLineToRelative(28f)
                horizontalLineTo(76f)
                verticalLineTo(112f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                horizontalLineTo(32f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(32f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(64f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(132f)
                horizontalLineToRelative(40f)
                verticalLineToRelative(28f)
                arcToRelative(28f, 28f, 0f, false, false, 28f, 28f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(20f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineToRelative(48f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(160f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                horizontalLineTo(168f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(20f)
                horizontalLineTo(144f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, -20f)
                verticalLineTo(96f)
                arcToRelative(20f, 20f, 0f, false, true, 20f, -20f)
                horizontalLineToRelative(12f)
                verticalLineTo(96f)
                arcTo(12f, 12f, 0f, false, false, 168f, 108f)
                close()
                moveTo(68f, 144f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(32f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(112f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(64f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
                moveToRelative(96f, 16f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(48f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineToRelative(48f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(168f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                close()
                moveToRelative(0f, -112f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(48f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(168f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                close()
            }
        }.build()
        return _TreeStructure!!
    }

@Suppress("ObjectPropertyName")
private var _TreeStructure: ImageVector? = null
