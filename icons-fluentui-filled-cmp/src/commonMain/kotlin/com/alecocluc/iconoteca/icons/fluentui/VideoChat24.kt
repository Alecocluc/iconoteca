package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VideoChat24: ImageVector
    get() {
        if (_VideoChat24 != null) {
            return _VideoChat24!!
        }
        _VideoChat24 = ImageVector.Builder(
            name = "VideoChat24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 8.25f)
                curveTo(2f, 6.45f, 3.46f, 5f, 5.25f, 5f)
                horizontalLineToRelative(6.5f)
                curveTo(13.55f, 5f, 15f, 6.46f, 15f, 8.25f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 1.52f, -1.04f, 2.8f, -2.45f, 3.15f)
                arcTo(6.5f, 6.5f, 0f, false, false, 2f, 11.8f)
                verticalLineTo(8.26f)
                close()
                moveToRelative(17.26f, 9.44f)
                lineTo(16f, 15.44f)
                verticalLineTo(8.56f)
                lineToRelative(3.26f, -2.25f)
                curveToRelative(1.16f, -0.8f, 2.74f, 0.03f, 2.74f, 1.44f)
                verticalLineToRelative(8.5f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -2.74f, 1.44f)
                close()
                moveTo(6.5f, 22f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, -4.81f, -2.83f)
                lineToRelative(-0.67f, 2.19f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.63f, 0.62f)
                lineToRelative(2.18f, -0.67f)
                curveToRelative(0.8f, 0.44f, 1.7f, 0.7f, 2.67f, 0.7f)
                close()
                moveToRelative(-2f, -6f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, -1f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                horizontalLineToRelative(-4f)
                close()
                moveToRelative(2f, 2f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, -1f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                close()
            }
        }.build()
        return _VideoChat24!!
    }

@Suppress("ObjectPropertyName")
private var _VideoChat24: ImageVector? = null
