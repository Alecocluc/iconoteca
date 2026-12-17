package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.TreeStructure: ImageVector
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
                moveTo(152f, 96f)
                verticalLineTo(80f)
                horizontalLineToRelative(-8f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, 16f)
                verticalLineToRelative(64f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineToRelative(8f)
                verticalLineTo(160f)
                arcToRelative(16f, 16f, 0f, false, true, 16f, -16f)
                horizontalLineToRelative(48f)
                arcToRelative(16f, 16f, 0f, false, true, 16f, 16f)
                verticalLineToRelative(48f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(168f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(192f)
                horizontalLineToRelative(-8f)
                arcToRelative(32f, 32f, 0f, false, true, -32f, -32f)
                verticalLineTo(136f)
                horizontalLineTo(80f)
                verticalLineToRelative(8f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(32f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(112f)
                arcTo(16f, 16f, 0f, false, true, 32f, 96f)
                horizontalLineTo(64f)
                arcToRelative(16f, 16f, 0f, false, true, 16f, 16f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(32f)
                verticalLineTo(96f)
                arcToRelative(32f, 32f, 0f, false, true, 32f, -32f)
                horizontalLineToRelative(8f)
                verticalLineTo(48f)
                arcToRelative(16f, 16f, 0f, false, true, 16f, -16f)
                horizontalLineToRelative(48f)
                arcToRelative(16f, 16f, 0f, false, true, 16f, 16f)
                verticalLineTo(96f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(168f)
                arcTo(16f, 16f, 0f, false, true, 152f, 96f)
                close()
            }
        }.build()
        return _TreeStructure!!
    }

@Suppress("ObjectPropertyName")
private var _TreeStructure: ImageVector? = null
