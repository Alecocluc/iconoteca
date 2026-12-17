package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VideoChat28: ImageVector
    get() {
        if (_VideoChat28 != null) {
            return _VideoChat28!!
        }
        _VideoChat28 = ImageVector.Builder(
            name = "VideoChat28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 9.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 5.75f, 6f)
                horizontalLineToRelative(8.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 18f, 9.75f)
                verticalLineToRelative(8.5f)
                curveToRelative(0f, 1.96f, -1.5f, 3.57f, -3.42f, 3.74f)
                arcTo(7.49f, 7.49f, 0f, false, false, 2f, 14.4f)
                verticalLineTo(9.75f)
                close()
                moveToRelative(21.25f, 10.93f)
                lineTo(19f, 17.75f)
                verticalLineToRelative(-7.5f)
                lineToRelative(4.25f, -2.94f)
                curveToRelative(1.16f, -0.8f, 2.75f, 0.03f, 2.75f, 1.44f)
                verticalLineToRelative(10.5f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -2.75f, 1.43f)
                close()
                moveTo(14f, 19.5f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, -9.64f, 5.69f)
                lineToRelative(-2.72f, 0.79f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.62f, -0.62f)
                lineToRelative(0.8f, -2.71f)
                arcTo(6.5f, 6.5f, 0f, true, true, 14f, 19.5f)
                close()
                moveTo(5f, 18f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(5f)
                close()
                moveToRelative(-0.5f, 2.5f)
                curveToRelative(0f, 0.28f, 0.23f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                close()
            }
        }.build()
        return _VideoChat28!!
    }

@Suppress("ObjectPropertyName")
private var _VideoChat28: ImageVector? = null
