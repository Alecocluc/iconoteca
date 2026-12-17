package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BoardHeart20: ImageVector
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
                moveTo(9.5f, 7f)
                verticalLineTo(3f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(6.5f)
                close()
                moveToRelative(1.25f, 8.41f)
                lineToRelative(3.43f, 3.46f)
                curveToRelative(0.18f, 0.17f, 0.46f, 0.17f, 0.64f, 0f)
                lineToRelative(3.43f, -3.46f)
                arcTo(2.6f, 2.6f, 0f, false, false, 17f, 11.06f)
                arcToRelative(2.55f, 2.55f, 0f, false, false, -2.38f, 0.7f)
                lineToRelative(-0.12f, 0.12f)
                lineToRelative(-0.12f, -0.12f)
                arcToRelative(2.55f, 2.55f, 0f, false, false, -3.84f, 0.24f)
                arcToRelative(2.6f, 2.6f, 0f, false, false, 0.21f, 3.41f)
                close()
                moveTo(9.5f, 17f)
                verticalLineToRelative(-1.58f)
                arcToRelative(3.6f, 3.6f, 0f, false, true, 0f, -3.67f)
                verticalLineTo(8f)
                horizontalLineTo(3f)
                verticalLineToRelative(6f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(3.5f)
                close()
                moveToRelative(5f, -6.43f)
                arcToRelative(3.55f, 3.55f, 0f, false, true, 2.5f, -0.53f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineToRelative(-3.5f)
                verticalLineToRelative(7.66f)
                arcToRelative(3.55f, 3.55f, 0f, false, true, 4f, -0.09f)
                close()
            }
        }.build()
        return _BoardHeart20!!
    }

@Suppress("ObjectPropertyName")
private var _BoardHeart20: ImageVector? = null
