package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.TreeStructure: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(72f, 112f)
                verticalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(112f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(64f)
                arcTo(8f, 8f, 0f, false, true, 72f, 112f)
                close()
                moveTo(216f, 40f)
                horizontalLineTo(168f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(48f)
                arcTo(8f, 8f, 0f, false, false, 216f, 40f)
                close()
                moveToRelative(0f, 112f)
                horizontalLineTo(168f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(160f)
                arcTo(8f, 8f, 0f, false, false, 216f, 152f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(168f, 112f)
                horizontalLineToRelative(48f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(48f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, -16f)
                horizontalLineTo(168f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, 16f)
                verticalLineTo(64f)
                horizontalLineToRelative(-8f)
                arcToRelative(32f, 32f, 0f, false, false, -32f, 32f)
                verticalLineToRelative(24f)
                horizontalLineTo(80f)
                verticalLineToRelative(-8f)
                arcTo(16f, 16f, 0f, false, false, 64f, 96f)
                horizontalLineTo(32f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, 16f)
                verticalLineToRelative(32f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(64f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineToRelative(-8f)
                horizontalLineToRelative(32f)
                verticalLineToRelative(24f)
                arcToRelative(32f, 32f, 0f, false, false, 32f, 32f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(16f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineToRelative(48f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(160f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, -16f)
                horizontalLineTo(168f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, 16f)
                verticalLineToRelative(16f)
                horizontalLineToRelative(-8f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(96f)
                arcToRelative(16f, 16f, 0f, false, true, 16f, -16f)
                horizontalLineToRelative(8f)
                verticalLineTo(96f)
                arcTo(16f, 16f, 0f, false, false, 168f, 112f)
                close()
                moveTo(64f, 144f)
                horizontalLineTo(32f)
                verticalLineTo(112f)
                horizontalLineTo(64f)
                verticalLineToRelative(32f)
                close()
                moveToRelative(104f, 16f)
                horizontalLineToRelative(48f)
                verticalLineToRelative(48f)
                horizontalLineTo(168f)
                close()
                moveToRelative(0f, -112f)
                horizontalLineToRelative(48f)
                verticalLineTo(96f)
                horizontalLineTo(168f)
                close()
            }
        }.build()
        return _TreeStructure!!
    }

@Suppress("ObjectPropertyName")
private var _TreeStructure: ImageVector? = null
