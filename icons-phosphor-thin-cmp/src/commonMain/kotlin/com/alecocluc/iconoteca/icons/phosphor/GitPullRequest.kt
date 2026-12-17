package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.GitPullRequest: ImageVector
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
                moveTo(100f, 64f)
                arcTo(28f, 28f, 0f, true, false, 68f, 91.71f)
                verticalLineToRelative(72.58f)
                arcToRelative(28f, 28f, 0f, true, false, 8f, 0f)
                verticalLineTo(91.71f)
                arcTo(28f, 28f, 0f, false, false, 100f, 64f)
                close()
                moveTo(52f, 64f)
                arcTo(20f, 20f, 0f, true, true, 72f, 84f)
                arcTo(20f, 20f, 0f, false, true, 52f, 64f)
                close()
                moveTo(92f, 192f)
                arcToRelative(20f, 20f, 0f, true, true, -20f, -20f)
                arcTo(20f, 20f, 0f, false, true, 92f, 192f)
                close()
                moveToRelative(112f, -27.71f)
                verticalLineTo(123.88f)
                arcToRelative(51.66f, 51.66f, 0f, false, false, -15.23f, -36.77f)
                lineTo(153.66f, 52f)
                horizontalLineTo(192f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(144f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(57.66f)
                lineToRelative(35.11f, 35.11f)
                arcTo(43.71f, 43.71f, 0f, false, true, 196f, 123.88f)
                verticalLineToRelative(40.41f)
                arcToRelative(28f, 28f, 0f, true, false, 8f, 0f)
                close()
                moveTo(200f, 212f)
                arcToRelative(20f, 20f, 0f, true, true, 20f, -20f)
                arcTo(20f, 20f, 0f, false, true, 200f, 212f)
                close()
            }
        }.build()
        return _GitPullRequest!!
    }

@Suppress("ObjectPropertyName")
private var _GitPullRequest: ImageVector? = null
