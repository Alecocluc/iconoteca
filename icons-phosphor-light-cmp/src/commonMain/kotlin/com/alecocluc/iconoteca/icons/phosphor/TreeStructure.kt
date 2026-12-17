package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.TreeStructure: ImageVector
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
                moveTo(168f, 110f)
                horizontalLineToRelative(48f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(48f)
                arcToRelative(14f, 14f, 0f, false, false, -14f, -14f)
                horizontalLineTo(168f)
                arcToRelative(14f, 14f, 0f, false, false, -14f, 14f)
                verticalLineTo(66f)
                horizontalLineTo(144f)
                arcToRelative(30f, 30f, 0f, false, false, -30f, 30f)
                verticalLineToRelative(26f)
                horizontalLineTo(78f)
                verticalLineTo(112f)
                arcTo(14f, 14f, 0f, false, false, 64f, 98f)
                horizontalLineTo(32f)
                arcToRelative(14f, 14f, 0f, false, false, -14f, 14f)
                verticalLineToRelative(32f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(64f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(134f)
                horizontalLineToRelative(36f)
                verticalLineToRelative(26f)
                arcToRelative(30f, 30f, 0f, false, false, 30f, 30f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(18f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineToRelative(48f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(160f)
                arcToRelative(14f, 14f, 0f, false, false, -14f, -14f)
                horizontalLineTo(168f)
                arcToRelative(14f, 14f, 0f, false, false, -14f, 14f)
                verticalLineToRelative(18f)
                horizontalLineTo(144f)
                arcToRelative(18f, 18f, 0f, false, true, -18f, -18f)
                verticalLineTo(96f)
                arcToRelative(18f, 18f, 0f, false, true, 18f, -18f)
                horizontalLineToRelative(10f)
                verticalLineTo(96f)
                arcTo(14f, 14f, 0f, false, false, 168f, 110f)
                close()
                moveTo(66f, 144f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(32f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(112f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(64f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
                moveToRelative(100f, 16f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(48f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(48f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(168f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                close()
                moveToRelative(0f, -112f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(48f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineTo(96f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(168f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                close()
            }
        }.build()
        return _TreeStructure!!
    }

@Suppress("ObjectPropertyName")
private var _TreeStructure: ImageVector? = null
