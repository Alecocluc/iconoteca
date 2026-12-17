package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.GitBranch: ImageVector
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
            ) {
                moveTo(220f, 64f)
                arcToRelative(28f, 28f, 0f, true, false, -32f, 27.71f)
                verticalLineTo(104f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, 20f)
                horizontalLineTo(96f)
                arcToRelative(27.9f, 27.9f, 0f, false, false, -20f, 8.43f)
                verticalLineTo(91.71f)
                arcToRelative(28f, 28f, 0f, true, false, -8f, 0f)
                verticalLineToRelative(72.58f)
                arcToRelative(28f, 28f, 0f, true, false, 8f, 0f)
                verticalLineTo(152f)
                arcToRelative(20f, 20f, 0f, false, true, 20f, -20f)
                horizontalLineToRelative(72f)
                arcToRelative(28f, 28f, 0f, false, false, 28f, -28f)
                verticalLineTo(91.71f)
                arcTo(28f, 28f, 0f, false, false, 220f, 64f)
                close()
                moveTo(52f, 64f)
                arcTo(20f, 20f, 0f, true, true, 72f, 84f)
                arcTo(20f, 20f, 0f, false, true, 52f, 64f)
                close()
                moveTo(92f, 192f)
                arcToRelative(20f, 20f, 0f, true, true, -20f, -20f)
                arcTo(20f, 20f, 0f, false, true, 92f, 192f)
                close()
                moveTo(192f, 84f)
                arcToRelative(20f, 20f, 0f, true, true, 20f, -20f)
                arcTo(20f, 20f, 0f, false, true, 192f, 84f)
                close()
            }
        }.build()
        return _GitBranch!!
    }

@Suppress("ObjectPropertyName")
private var _GitBranch: ImageVector? = null
