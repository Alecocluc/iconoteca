package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.GitMerge: ImageVector
    get() {
        if (_GitMerge != null) {
            return _GitMerge!!
        }
        _GitMerge = ImageVector.Builder(
            name = "GitMerge",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(104f, 56f)
                arcTo(24f, 24f, 0f, true, true, 80f, 32f)
                arcTo(24f, 24f, 0f, false, true, 104f, 56f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 112f)
                arcToRelative(32.06f, 32.06f, 0f, false, false, -31f, 24f)
                horizontalLineTo(152f)
                arcToRelative(40.19f, 40.19f, 0f, false, true, -32f, -16f)
                lineTo(93.69f, 84.92f)
                arcTo(32f, 32f, 0f, true, false, 72f, 87f)
                verticalLineToRelative(82f)
                arcToRelative(32f, 32f, 0f, true, false, 16f, 0f)
                verticalLineTo(104f)
                lineToRelative(19.2f, 25.6f)
                arcTo(56.26f, 56.26f, 0f, false, false, 152f, 152f)
                horizontalLineToRelative(25f)
                arcToRelative(32f, 32f, 0f, true, false, 31f, -40f)
                close()
                moveTo(64f, 56f)
                arcTo(16f, 16f, 0f, true, true, 80f, 72f)
                arcTo(16f, 16f, 0f, false, true, 64f, 56f)
                close()
                moveTo(96f, 200f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 96f, 200f)
                close()
                moveToRelative(112f, -40f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 208f, 160f)
                close()
            }
        }.build()
        return _GitMerge!!
    }

@Suppress("ObjectPropertyName")
private var _GitMerge: ImageVector? = null
