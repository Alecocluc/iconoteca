package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.GitPullRequest: ImageVector
    get() {
        if (_GitPullRequest != null) {
            return _GitPullRequest!!
        }
        _GitPullRequest = ImageVector.Builder(
            name = "GitPullRequest",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(212f, 158.06f)
                verticalLineTo(123.88f)
                arcToRelative(59.61f, 59.61f, 0f, false, false, -17.57f, -42.42f)
                lineTo(173f, 60f)
                horizontalLineToRelative(19f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(144f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineTo(96f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(77f)
                lineToRelative(21.46f, 21.46f)
                arcTo(35.76f, 35.76f, 0f, false, true, 188f, 123.88f)
                verticalLineToRelative(34.18f)
                arcToRelative(36f, 36f, 0f, true, false, 24f, 0f)
                close()
                moveTo(200f, 204f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 200f, 204f)
                close()
                moveTo(108f, 64f)
                arcTo(36f, 36f, 0f, true, false, 60f, 97.94f)
                verticalLineToRelative(60.12f)
                arcToRelative(36f, 36f, 0f, true, false, 24f, 0f)
                verticalLineTo(97.94f)
                arcTo(36.07f, 36.07f, 0f, false, false, 108f, 64f)
                close()
                moveTo(72f, 204f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 72f, 204f)
                close()
                moveTo(72f, 76f)
                arcTo(12f, 12f, 0f, true, true, 84f, 64f)
                arcTo(12f, 12f, 0f, false, true, 72f, 76f)
                close()
            }
        }.build()
        return _GitPullRequest!!
    }

@Suppress("ObjectPropertyName")
private var _GitPullRequest: ImageVector? = null
