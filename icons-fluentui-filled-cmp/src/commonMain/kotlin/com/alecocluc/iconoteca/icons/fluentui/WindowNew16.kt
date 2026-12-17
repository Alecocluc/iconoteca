package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WindowNew16: ImageVector
    get() {
        if (_WindowNew16 != null) {
            return _WindowNew16!!
        }
        _WindowNew16 = ImageVector.Builder(
            name = "WindowNew16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.5f, 2f)
                arcTo(2.5f, 2.5f, 0f, false, true, 14f, 4.5f)
                verticalLineToRelative(5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.04f, 2.46f)
                arcTo(2.5f, 2.5f, 0f, false, true, 9.5f, 14f)
                horizontalLineTo(6f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(6.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.04f, -2.46f)
                arcTo(2.5f, 2.5f, 0f, false, true, 6.5f, 2f)
                horizontalLineToRelative(5f)
                close()
                moveTo(4f, 5.09f)
                curveToRelative(-0.58f, 0.2f, -1f, 0.76f, -1f, 1.41f)
                verticalLineTo(10f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(3.5f)
                curveToRelative(0.65f, 0f, 1.2f, -0.42f, 1.41f, -1f)
                horizontalLineTo(6.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4f, 9.5f)
                verticalLineTo(5.09f)
                close()
                moveTo(8f, 5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(1.3f)
                lineTo(6.64f, 8.65f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, 0.7f)
                lineTo(10f, 6.71f)
                verticalLineTo(8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineTo(8f)
                close()
            }
        }.build()
        return _WindowNew16!!
    }

@Suppress("ObjectPropertyName")
private var _WindowNew16: ImageVector? = null
