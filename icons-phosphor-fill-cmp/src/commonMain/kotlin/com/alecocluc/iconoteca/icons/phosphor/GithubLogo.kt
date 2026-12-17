package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.GithubLogo: ImageVector
    get() {
        if (_GithubLogo != null) {
            return _GithubLogo!!
        }
        _GithubLogo = ImageVector.Builder(
            name = "GithubLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 104f)
                verticalLineToRelative(8f)
                arcToRelative(56.06f, 56.06f, 0f, false, true, -48.44f, 55.47f)
                arcTo(39.8f, 39.8f, 0f, false, true, 176f, 192f)
                verticalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(104f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(216f)
                horizontalLineTo(72f)
                arcToRelative(40f, 40f, 0f, false, true, -40f, -40f)
                arcTo(24f, 24f, 0f, false, false, 8f, 152f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                arcToRelative(40f, 40f, 0f, false, true, 40f, 40f)
                arcToRelative(24f, 24f, 0f, false, false, 24f, 24f)
                horizontalLineTo(96f)
                verticalLineToRelative(-8f)
                arcToRelative(39.8f, 39.8f, 0f, false, true, 8.44f, -24.53f)
                arcTo(56.06f, 56.06f, 0f, false, true, 56f, 112f)
                verticalLineToRelative(-8f)
                arcToRelative(58.14f, 58.14f, 0f, false, true, 7.69f, -28.32f)
                arcTo(59.78f, 59.78f, 0f, false, true, 69.07f, 28f)
                arcTo(8f, 8f, 0f, false, true, 76f, 24f)
                arcToRelative(59.75f, 59.75f, 0f, false, true, 48f, 24f)
                horizontalLineToRelative(24f)
                arcToRelative(59.75f, 59.75f, 0f, false, true, 48f, -24f)
                arcToRelative(8f, 8f, 0f, false, true, 6.93f, 4f)
                arcToRelative(59.74f, 59.74f, 0f, false, true, 5.37f, 47.68f)
                arcTo(58f, 58f, 0f, false, true, 216f, 104f)
                close()
            }
        }.build()
        return _GithubLogo!!
    }

@Suppress("ObjectPropertyName")
private var _GithubLogo: ImageVector? = null
