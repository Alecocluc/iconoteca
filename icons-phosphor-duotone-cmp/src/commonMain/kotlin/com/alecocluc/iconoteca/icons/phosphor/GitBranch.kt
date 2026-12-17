package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.GitBranch: ImageVector
    get() {
        if (_GitBranch != null) {
            return _GitBranch!!
        }
        _GitBranch = ImageVector.Builder(
            name = "GitBranch",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(216f, 64f)
                arcToRelative(24f, 24f, 0f, true, true, -24f, -24f)
                arcTo(24f, 24f, 0f, false, true, 216f, 64f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 64f)
                arcToRelative(32f, 32f, 0f, true, false, -40f, 31f)
                verticalLineToRelative(9f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(96f)
                arcToRelative(31.71f, 31.71f, 0f, false, false, -16f, 4.31f)
                verticalLineTo(95f)
                arcToRelative(32f, 32f, 0f, true, false, -16f, 0f)
                verticalLineToRelative(66f)
                arcToRelative(32f, 32f, 0f, true, false, 16f, 0f)
                verticalLineToRelative(-9f)
                arcToRelative(16f, 16f, 0f, false, true, 16f, -16f)
                horizontalLineToRelative(72f)
                arcToRelative(32f, 32f, 0f, false, false, 32f, -32f)
                verticalLineTo(95f)
                arcTo(32.06f, 32.06f, 0f, false, false, 224f, 64f)
                close()
                moveTo(56f, 64f)
                arcTo(16f, 16f, 0f, true, true, 72f, 80f)
                arcTo(16f, 16f, 0f, false, true, 56f, 64f)
                close()
                moveTo(88f, 192f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 88f, 192f)
                close()
                moveTo(192f, 80f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 192f, 80f)
                close()
            }
        }.build()
        return _GitBranch!!
    }

@Suppress("ObjectPropertyName")
private var _GitBranch: ImageVector? = null
