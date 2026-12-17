package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.GitPullRequest: ImageVector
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
                moveTo(102f, 64f)
                arcTo(30f, 30f, 0f, true, false, 66f, 93.4f)
                verticalLineToRelative(69.2f)
                arcToRelative(30f, 30f, 0f, true, false, 12f, 0f)
                verticalLineTo(93.4f)
                arcTo(30.05f, 30.05f, 0f, false, false, 102f, 64f)
                close()
                moveTo(54f, 64f)
                arcTo(18f, 18f, 0f, true, true, 72f, 82f)
                arcTo(18f, 18f, 0f, false, true, 54f, 64f)
                close()
                moveTo(90f, 192f)
                arcToRelative(18f, 18f, 0f, true, true, -18f, -18f)
                arcTo(18f, 18f, 0f, false, true, 90f, 192f)
                close()
                moveToRelative(116f, -29.4f)
                verticalLineTo(123.88f)
                arcTo(53.65f, 53.65f, 0f, false, false, 190.18f, 85.7f)
                lineTo(158.48f, 54f)
                horizontalLineTo(192f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(144f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(62.48f)
                lineToRelative(31.7f, 31.7f)
                arcToRelative(41.75f, 41.75f, 0f, false, true, 12.3f, 29.7f)
                verticalLineTo(162.6f)
                arcToRelative(30f, 30f, 0f, true, false, 12f, 0f)
                close()
                moveTo(200f, 210f)
                arcToRelative(18f, 18f, 0f, true, true, 18f, -18f)
                arcTo(18f, 18f, 0f, false, true, 200f, 210f)
                close()
            }
        }.build()
        return _GitPullRequest!!
    }

@Suppress("ObjectPropertyName")
private var _GitPullRequest: ImageVector? = null
