package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.GitBranch: ImageVector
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
                moveTo(222f, 64f)
                arcToRelative(30f, 30f, 0f, true, false, -36f, 29.4f)
                verticalLineTo(104f)
                arcToRelative(18f, 18f, 0f, false, true, -18f, 18f)
                horizontalLineTo(96f)
                arcToRelative(29.82f, 29.82f, 0f, false, false, -18f, 6f)
                verticalLineTo(93.4f)
                arcToRelative(30f, 30f, 0f, true, false, -12f, 0f)
                verticalLineToRelative(69.2f)
                arcToRelative(30f, 30f, 0f, true, false, 12f, 0f)
                verticalLineTo(152f)
                arcToRelative(18f, 18f, 0f, false, true, 18f, -18f)
                horizontalLineToRelative(72f)
                arcToRelative(30f, 30f, 0f, false, false, 30f, -30f)
                verticalLineTo(93.4f)
                arcTo(30.05f, 30.05f, 0f, false, false, 222f, 64f)
                close()
                moveTo(54f, 64f)
                arcTo(18f, 18f, 0f, true, true, 72f, 82f)
                arcTo(18f, 18f, 0f, false, true, 54f, 64f)
                close()
                moveTo(90f, 192f)
                arcToRelative(18f, 18f, 0f, true, true, -18f, -18f)
                arcTo(18f, 18f, 0f, false, true, 90f, 192f)
                close()
                moveTo(192f, 82f)
                arcToRelative(18f, 18f, 0f, true, true, 18f, -18f)
                arcTo(18f, 18f, 0f, false, true, 192f, 82f)
                close()
            }
        }.build()
        return _GitBranch!!
    }

@Suppress("ObjectPropertyName")
private var _GitBranch: ImageVector? = null
