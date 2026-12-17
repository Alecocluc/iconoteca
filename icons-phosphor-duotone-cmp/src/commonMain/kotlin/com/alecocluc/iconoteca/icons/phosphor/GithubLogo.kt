package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.GithubLogo: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(208f, 104f)
                verticalLineToRelative(8f)
                arcToRelative(48f, 48f, 0f, false, true, -48f, 48f)
                horizontalLineTo(136f)
                arcToRelative(32f, 32f, 0f, false, true, 32f, 32f)
                verticalLineToRelative(40f)
                horizontalLineTo(104f)
                verticalLineTo(192f)
                arcToRelative(32f, 32f, 0f, false, true, 32f, -32f)
                horizontalLineTo(112f)
                arcToRelative(48f, 48f, 0f, false, true, -48f, -48f)
                verticalLineToRelative(-8f)
                arcToRelative(49.28f, 49.28f, 0f, false, true, 8.51f, -27.3f)
                arcTo(51.92f, 51.92f, 0f, false, true, 76f, 32f)
                arcToRelative(52f, 52f, 0f, false, true, 43.83f, 24f)
                horizontalLineToRelative(32.34f)
                arcTo(52f, 52f, 0f, false, true, 196f, 32f)
                arcToRelative(51.92f, 51.92f, 0f, false, true, 3.49f, 44.7f)
                arcTo(49.28f, 49.28f, 0f, false, true, 208f, 104f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208.3f, 75.68f)
                arcTo(59.74f, 59.74f, 0f, false, false, 202.93f, 28f)
                arcTo(8f, 8f, 0f, false, false, 196f, 24f)
                arcToRelative(59.75f, 59.75f, 0f, false, false, -48f, 24f)
                horizontalLineTo(124f)
                arcTo(59.75f, 59.75f, 0f, false, false, 76f, 24f)
                arcToRelative(8f, 8f, 0f, false, false, -6.93f, 4f)
                arcToRelative(59.78f, 59.78f, 0f, false, false, -5.38f, 47.68f)
                arcTo(58.14f, 58.14f, 0f, false, false, 56f, 104f)
                verticalLineToRelative(8f)
                arcToRelative(56.06f, 56.06f, 0f, false, false, 48.44f, 55.47f)
                arcTo(39.8f, 39.8f, 0f, false, false, 96f, 192f)
                verticalLineToRelative(8f)
                horizontalLineTo(72f)
                arcToRelative(24f, 24f, 0f, false, true, -24f, -24f)
                arcTo(40f, 40f, 0f, false, false, 8f, 136f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                arcToRelative(24f, 24f, 0f, false, true, 24f, 24f)
                arcToRelative(40f, 40f, 0f, false, false, 40f, 40f)
                horizontalLineTo(96f)
                verticalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(192f)
                arcToRelative(24f, 24f, 0f, false, true, 48f, 0f)
                verticalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(192f)
                arcToRelative(39.8f, 39.8f, 0f, false, false, -8.44f, -24.53f)
                arcTo(56.06f, 56.06f, 0f, false, false, 216f, 112f)
                verticalLineToRelative(-8f)
                arcTo(58f, 58f, 0f, false, false, 208.3f, 75.68f)
                close()
                moveTo(200f, 112f)
                arcToRelative(40f, 40f, 0f, false, true, -40f, 40f)
                horizontalLineTo(112f)
                arcToRelative(40f, 40f, 0f, false, true, -40f, -40f)
                verticalLineToRelative(-8f)
                arcToRelative(41.74f, 41.74f, 0f, false, true, 6.9f, -22.48f)
                arcTo(8f, 8f, 0f, false, false, 80f, 73.83f)
                arcToRelative(43.81f, 43.81f, 0f, false, true, 0.79f, -33.58f)
                arcToRelative(43.88f, 43.88f, 0f, false, true, 32.32f, 20.06f)
                arcTo(8f, 8f, 0f, false, false, 119.82f, 64f)
                horizontalLineToRelative(32.35f)
                arcToRelative(8f, 8f, 0f, false, false, 6.74f, -3.69f)
                arcToRelative(43.87f, 43.87f, 0f, false, true, 32.32f, -20.06f)
                arcTo(43.81f, 43.81f, 0f, false, true, 192f, 73.83f)
                arcToRelative(8.09f, 8.09f, 0f, false, false, 1f, 7.65f)
                arcTo(41.76f, 41.76f, 0f, false, true, 200f, 104f)
                close()
            }
        }.build()
        return _GithubLogo!!
    }

@Suppress("ObjectPropertyName")
private var _GithubLogo: ImageVector? = null
