package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.GitPullRequest: ImageVector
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
                moveTo(104f, 64f)
                arcTo(32f, 32f, 0f, true, false, 64f, 95f)
                verticalLineToRelative(66f)
                arcToRelative(32f, 32f, 0f, true, false, 16f, 0f)
                verticalLineTo(95f)
                arcTo(32.06f, 32.06f, 0f, false, false, 104f, 64f)
                close()
                moveTo(88f, 192f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 88f, 192f)
                close()
                moveToRelative(144f, 0f)
                arcToRelative(32f, 32f, 0f, true, true, -40f, -31f)
                verticalLineTo(123.88f)
                arcTo(39.71f, 39.71f, 0f, false, false, 180.28f, 95.6f)
                lineTo(152f, 67.31f)
                verticalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(163.31f)
                lineTo(191.6f, 84.28f)
                arcToRelative(55.67f, 55.67f, 0f, false, true, 16.4f, 39.6f)
                verticalLineTo(161f)
                arcTo(32.06f, 32.06f, 0f, false, true, 232f, 192f)
                close()
            }
        }.build()
        return _GitPullRequest!!
    }

@Suppress("ObjectPropertyName")
private var _GitPullRequest: ImageVector? = null
