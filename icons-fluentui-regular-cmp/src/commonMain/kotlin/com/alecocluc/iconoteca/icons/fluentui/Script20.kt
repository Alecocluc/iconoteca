package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Script20: ImageVector
    get() {
        if (_Script20 != null) {
            return _Script20!!
        }
        _Script20 = ImageVector.Builder(
            name = "Script20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.56f, 2f)
                horizontalLineTo(6.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4f, 4.5f)
                verticalLineTo(13f)
                horizontalLineTo(2f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(1.69f)
                arcTo(2.32f, 2.32f, 0f, false, false, 3.38f, 18f)
                horizontalLineToRelative(9.14f)
                arcTo(2.5f, 2.5f, 0f, false, false, 15f, 15.53f)
                verticalLineTo(7f)
                horizontalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 16.56f, 2f)
                close()
                moveTo(6.5f, 3f)
                horizontalLineToRelative(8f)
                curveToRelative(-0.3f, 0.39f, -0.47f, 0.86f, -0.5f, 1.38f)
                verticalLineTo(15.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -3f, 0f)
                verticalLineTo(14f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(5f)
                verticalLineTo(4.5f)
                curveTo(5f, 3.67f, 5.67f, 3f, 6.5f, 3f)
                close()
                moveToRelative(10f, 0f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineTo(6f)
                horizontalLineToRelative(-3f)
                verticalLineTo(4.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                close()
                moveTo(2f, 14f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(1.5f)
                curveToRelative(0f, 0.56f, 0.19f, 1.08f, 0.5f, 1.5f)
                horizontalLineTo(3.37f)
                curveTo(2.6f, 17f, 2f, 16.42f, 2f, 15.69f)
                verticalLineTo(14f)
                close()
            }
        }.build()
        return _Script20!!
    }

@Suppress("ObjectPropertyName")
private var _Script20: ImageVector? = null
