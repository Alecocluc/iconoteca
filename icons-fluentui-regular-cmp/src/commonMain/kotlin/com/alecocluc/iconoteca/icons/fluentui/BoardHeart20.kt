package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BoardHeart20: ImageVector
    get() {
        if (_BoardHeart20 != null) {
            return _BoardHeart20!!
        }
        _BoardHeart20 = ImageVector.Builder(
            name = "BoardHeart20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 3f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(4.92f)
                lineToRelative(-0.88f, -0.89f)
                arcToRelative(3.53f, 3.53f, 0f, false, true, -0.1f, -0.11f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(8.06f)
                lineTo(9.5f, 8f)
                verticalLineToRelative(3.75f)
                arcToRelative(3.59f, 3.59f, 0f, false, true, 1f, -1.09f)
                verticalLineTo(4f)
                horizontalLineTo(14f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(4.03f)
                curveToRelative(0.33f, -0.04f, 0.67f, -0.04f, 1f, 0.01f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineTo(6f)
                close()
                moveTo(4f, 6f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(3.5f)
                verticalLineToRelative(3f)
                lineTo(4f, 7.06f)
                verticalLineTo(6f)
                close()
                moveToRelative(13f, 5.06f)
                arcToRelative(2.6f, 2.6f, 0f, false, true, 1.25f, 4.35f)
                lineToRelative(-3.43f, 3.46f)
                arcToRelative(0.45f, 0.45f, 0f, false, true, -0.64f, 0f)
                lineToRelative(-3.43f, -3.46f)
                arcToRelative(2.6f, 2.6f, 0f, false, true, -0.21f, -3.41f)
                arcToRelative(2.55f, 2.55f, 0f, false, true, 3.84f, -0.24f)
                lineToRelative(0.12f, 0.12f)
                lineToRelative(0.12f, -0.12f)
                arcToRelative(2.55f, 2.55f, 0f, false, true, 2.38f, -0.7f)
                close()
            }
        }.build()
        return _BoardHeart20!!
    }

@Suppress("ObjectPropertyName")
private var _BoardHeart20: ImageVector? = null
