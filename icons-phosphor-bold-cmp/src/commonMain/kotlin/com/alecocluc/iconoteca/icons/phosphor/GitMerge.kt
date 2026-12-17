package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.GitMerge: ImageVector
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
            ) {
                moveTo(208f, 108f)
                arcToRelative(36.07f, 36.07f, 0f, false, false, -33.94f, 24f)
                horizontalLineTo(152f)
                arcToRelative(36.16f, 36.16f, 0f, false, true, -28.8f, -14.4f)
                lineTo(99.62f, 86.16f)
                arcTo(36f, 36f, 0f, true, false, 68f, 89.94f)
                verticalLineToRelative(76.12f)
                arcToRelative(36f, 36f, 0f, true, false, 24f, 0f)
                verticalLineTo(116f)
                lineToRelative(12f, 16f)
                arcToRelative(60.27f, 60.27f, 0f, false, false, 48f, 24f)
                horizontalLineToRelative(22.06f)
                arcTo(36f, 36f, 0f, true, false, 208f, 108f)
                close()
                moveTo(80f, 44f)
                arcTo(12f, 12f, 0f, true, true, 68f, 56f)
                arcTo(12f, 12f, 0f, false, true, 80f, 44f)
                close()
                moveToRelative(0f, 168f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 80f, 212f)
                close()
                moveToRelative(128f, -56f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 208f, 156f)
                close()
            }
        }.build()
        return _GitMerge!!
    }

@Suppress("ObjectPropertyName")
private var _GitMerge: ImageVector? = null
