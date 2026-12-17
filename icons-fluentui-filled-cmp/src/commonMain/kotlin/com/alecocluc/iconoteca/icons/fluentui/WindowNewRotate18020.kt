package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WindowNewRotate18020: ImageVector
    get() {
        if (_WindowNewRotate18020 != null) {
            return _WindowNewRotate18020!!
        }
        _WindowNewRotate18020 = ImageVector.Builder(
            name = "WindowNewRotate18020",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 17f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineTo(8f)
                arcToRelative(3f, 3f, 0f, false, true, 2.13f, -2.87f)
                arcTo(3f, 3f, 0f, false, true, 8f, 3f)
                horizontalLineToRelative(4.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 17f, 7.5f)
                verticalLineTo(12f)
                arcToRelative(3f, 3f, 0f, false, true, -2.13f, 2.87f)
                arcTo(3f, 3f, 0f, false, true, 12f, 17f)
                horizontalLineTo(6f)
                close()
                moveToRelative(9f, -3.27f)
                arcTo(2f, 2f, 0f, false, false, 16f, 12f)
                verticalLineTo(7.5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 12.5f, 4f)
                horizontalLineTo(8f)
                arcToRelative(2f, 2f, 0f, false, false, -1.73f, 1f)
                horizontalLineTo(12f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(5.73f)
                close()
                moveToRelative(-4.5f, 0.27f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(7.7f)
                lineToRelative(4.15f, -4.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, -0.7f)
                lineTo(7f, 12.29f)
                verticalLineTo(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(4f)
                close()
            }
        }.build()
        return _WindowNewRotate18020!!
    }

@Suppress("ObjectPropertyName")
private var _WindowNewRotate18020: ImageVector? = null
