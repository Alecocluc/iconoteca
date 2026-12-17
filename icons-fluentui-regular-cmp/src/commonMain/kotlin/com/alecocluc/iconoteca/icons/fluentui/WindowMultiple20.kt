package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WindowMultiple20: ImageVector
    get() {
        if (_WindowMultiple20 != null) {
            return _WindowMultiple20!!
        }
        _WindowMultiple20 = ImageVector.Builder(
            name = "WindowMultiple20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 2f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 4.5f)
                verticalLineToRelative(8f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 15f)
                horizontalLineToRelative(8f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-8f)
                arcTo(2.5f, 2.5f, 0f, false, false, 12.5f, 2f)
                horizontalLineToRelative(-8f)
                close()
                moveTo(3f, 12.5f)
                verticalLineTo(6f)
                horizontalLineToRelative(11f)
                verticalLineToRelative(6.5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-8f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 12.5f)
                close()
                moveTo(3f, 5f)
                verticalLineToRelative(-0.5f)
                curveTo(3f, 3.67f, 3.67f, 3f, 4.5f, 3f)
                horizontalLineToRelative(8f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineTo(5f)
                horizontalLineTo(3f)
                close()
                moveToRelative(4.5f, 13f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.45f, -2f)
                horizontalLineToRelative(1.04f)
                curveToRelative(0.2f, 0.58f, 0.76f, 1f, 1.41f, 1f)
                horizontalLineTo(14f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineTo(7.5f)
                curveToRelative(0f, -0.65f, -0.42f, -1.2f, -1f, -1.41f)
                verticalLineTo(5.05f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2f, 2.45f)
                verticalLineTo(14f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(7.5f)
                close()
            }
        }.build()
        return _WindowMultiple20!!
    }

@Suppress("ObjectPropertyName")
private var _WindowMultiple20: ImageVector? = null
