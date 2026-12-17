package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.TreeStructure: ImageVector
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
                moveTo(168f, 116f)
                horizontalLineToRelative(48f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(48f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, -20f)
                horizontalLineTo(168f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, 20f)
                verticalLineTo(60f)
                horizontalLineToRelative(-4f)
                arcToRelative(36f, 36f, 0f, false, false, -36f, 36f)
                verticalLineToRelative(20f)
                horizontalLineTo(84f)
                verticalLineToRelative(-4f)
                arcTo(20f, 20f, 0f, false, false, 64f, 92f)
                horizontalLineTo(32f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, 20f)
                verticalLineToRelative(32f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(64f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(24f)
                verticalLineToRelative(20f)
                arcToRelative(36f, 36f, 0f, false, false, 36f, 36f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(12f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineToRelative(48f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(160f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, -20f)
                horizontalLineTo(168f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, 20f)
                verticalLineToRelative(12f)
                horizontalLineToRelative(-4f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                verticalLineTo(96f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, -12f)
                horizontalLineToRelative(4f)
                verticalLineTo(96f)
                arcTo(20f, 20f, 0f, false, false, 168f, 116f)
                close()
                moveTo(60f, 140f)
                horizontalLineTo(36f)
                verticalLineTo(116f)
                horizontalLineTo(60f)
                close()
                moveToRelative(112f, 24f)
                horizontalLineToRelative(40f)
                verticalLineToRelative(40f)
                horizontalLineTo(172f)
                close()
                moveToRelative(0f, -112f)
                horizontalLineToRelative(40f)
                verticalLineTo(92f)
                horizontalLineTo(172f)
                close()
            }
        }.build()
        return _TreeStructure!!
    }

@Suppress("ObjectPropertyName")
private var _TreeStructure: ImageVector? = null
