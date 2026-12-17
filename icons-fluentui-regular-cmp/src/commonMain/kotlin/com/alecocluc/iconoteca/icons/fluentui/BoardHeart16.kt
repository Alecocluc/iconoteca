package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BoardHeart16: ImageVector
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
                moveTo(2f, 4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 2f)
                horizontalLineToRelative(7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 14f, 4.5f)
                verticalLineToRelative(1.86f)
                arcToRelative(3.54f, 3.54f, 0f, false, false, -1f, -0.32f)
                verticalLineTo(4.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(3f)
                curveToRelative(-0.34f, 0f, -0.67f, 0.06f, -1f, 0.16f)
                verticalLineTo(6f)
                horizontalLineTo(3f)
                verticalLineToRelative(5.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(2.42f)
                lineToRelative(1f, 1f)
                horizontalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 11.5f)
                verticalLineToRelative(-7f)
                close()
                moveTo(4.5f, 3f)
                curveTo(3.67f, 3f, 3f, 3.67f, 3f, 4.5f)
                verticalLineTo(5f)
                horizontalLineToRelative(4.5f)
                verticalLineTo(3f)
                horizontalLineToRelative(-3f)
                close()
                moveTo(13f, 7.06f)
                arcToRelative(2.54f, 2.54f, 0f, false, true, 1.25f, 0.7f)
                curveToRelative(1f, 1f, 1f, 2.64f, 0f, 3.65f)
                lineToRelative(-3.43f, 3.46f)
                arcToRelative(0.45f, 0.45f, 0f, false, true, -0.64f, 0f)
                lineTo(6.75f, 11.4f)
                arcToRelative(2.6f, 2.6f, 0f, false, true, 1.75f, -4.4f)
                curveToRelative(0.68f, -0.03f, 1.36f, 0.23f, 1.88f, 0.75f)
                lineToRelative(0.12f, 0.12f)
                lineToRelative(0.12f, -0.12f)
                arcToRelative(2.55f, 2.55f, 0f, false, true, 2.38f, -0.7f)
                close()
            }
        }.build()
        return _BoardHeart16!!
    }

@Suppress("ObjectPropertyName")
private var _BoardHeart16: ImageVector? = null
