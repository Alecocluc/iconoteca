package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BoardHeart16: ImageVector
    get() {
        if (_BoardHeart16 != null) {
            return _BoardHeart16!!
        }
        _BoardHeart16 = ImageVector.Builder(
            name = "BoardHeart16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.5f, 2f)
                verticalLineToRelative(3f)
                horizontalLineTo(2f)
                verticalLineToRelative(-0.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 2f)
                horizontalLineToRelative(3f)
                close()
                moveToRelative(1f, 0f)
                verticalLineToRelative(4f)
                curveToRelative(0.7f, -0.01f, 1.4f, 0.18f, 2f, 0.57f)
                arcToRelative(3.55f, 3.55f, 0f, false, true, 3.5f, -0.2f)
                verticalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 11.5f, 2f)
                horizontalLineToRelative(-3f)
                close()
                moveToRelative(-1f, 4f)
                verticalLineToRelative(0.16f)
                arcToRelative(3.6f, 3.6f, 0f, false, false, -1.46f, 5.95f)
                lineToRelative(1.46f, 1.47f)
                verticalLineTo(14f)
                horizontalLineToRelative(-3f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 11.5f)
                verticalLineTo(6f)
                horizontalLineToRelative(5.5f)
                close()
                moveToRelative(-0.75f, 5.41f)
                lineToRelative(3.43f, 3.46f)
                curveToRelative(0.18f, 0.17f, 0.46f, 0.17f, 0.64f, 0f)
                lineToRelative(3.43f, -3.46f)
                arcTo(2.6f, 2.6f, 0f, false, false, 14f, 7.54f)
                arcToRelative(2.55f, 2.55f, 0f, false, false, -3.38f, 0.22f)
                lineToRelative(-0.12f, 0.12f)
                lineToRelative(-0.12f, -0.12f)
                arcToRelative(2.54f, 2.54f, 0f, false, false, -3.63f, 0f)
                curveToRelative(-1f, 1f, -1f, 2.64f, 0f, 3.65f)
                close()
            }
        }.build()
        return _BoardHeart16!!
    }

@Suppress("ObjectPropertyName")
private var _BoardHeart16: ImageVector? = null
