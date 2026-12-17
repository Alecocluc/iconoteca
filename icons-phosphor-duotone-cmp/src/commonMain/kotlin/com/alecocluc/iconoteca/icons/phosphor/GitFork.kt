package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.GitFork: ImageVector
    get() {
        if (_GitFork != null) {
            return _GitFork!!
        }
        _GitFork = ImageVector.Builder(
            name = "GitFork",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(88f, 64f)
                arcTo(24f, 24f, 0f, true, true, 64f, 40f)
                arcTo(24f, 24f, 0f, false, true, 88f, 64f)
                close()
                moveTo(192f, 40f)
                arcToRelative(24f, 24f, 0f, true, false, 24f, 24f)
                arcTo(24f, 24f, 0f, false, false, 192f, 40f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 64f)
                arcToRelative(32f, 32f, 0f, true, false, -40f, 31f)
                verticalLineToRelative(9f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(88f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(95f)
                arcToRelative(32f, 32f, 0f, true, false, -16f, 0f)
                verticalLineToRelative(9f)
                arcToRelative(32f, 32f, 0f, false, false, 32f, 32f)
                horizontalLineToRelative(32f)
                verticalLineToRelative(25f)
                arcToRelative(32f, 32f, 0f, true, false, 16f, 0f)
                verticalLineTo(136f)
                horizontalLineToRelative(32f)
                arcToRelative(32f, 32f, 0f, false, false, 32f, -32f)
                verticalLineTo(95f)
                arcTo(32.06f, 32.06f, 0f, false, false, 224f, 64f)
                close()
                moveTo(48f, 64f)
                arcTo(16f, 16f, 0f, true, true, 64f, 80f)
                arcTo(16f, 16f, 0f, false, true, 48f, 64f)
                close()
                moveToRelative(96f, 128f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 144f, 192f)
                close()
                moveTo(192f, 80f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 192f, 80f)
                close()
            }
        }.build()
        return _GitFork!!
    }

@Suppress("ObjectPropertyName")
private var _GitFork: ImageVector? = null
