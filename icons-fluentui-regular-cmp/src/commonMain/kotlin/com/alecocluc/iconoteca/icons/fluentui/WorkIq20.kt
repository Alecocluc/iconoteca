package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WorkIq20: ImageVector
    get() {
        if (_WorkIq20 != null) {
            return _WorkIq20!!
        }
        _WorkIq20 = ImageVector.Builder(
            name = "WorkIq20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 3f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                arcToRelative(5f, 5f, 0f, false, true, -3f, 4.58f)
                verticalLineTo(16f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(17f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineToRelative(-0.1f)
                curveToRelative(-0.32f, 0.06f, -0.66f, 0.1f, -1f, 0.1f)
                horizontalLineToRelative(-1f)
                arcToRelative(3f, 3f, 0f, true, true, 3f, -3f)
                verticalLineToRelative(1.46f)
                arcTo(4f, 4f, 0f, false, false, 17f, 11f)
                arcToRelative(7f, 7f, 0f, true, false, -14f, 0f)
                verticalLineToRelative(0.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5.5f, 14f)
                horizontalLineTo(7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(5.5f)
                arcTo(3.5f, 3.5f, 0f, false, true, 2f, 11.5f)
                verticalLineTo(11f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                close()
                moveToRelative(2f, 8f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, 4f)
                horizontalLineToRelative(1f)
                arcToRelative(4f, 4f, 0f, false, false, 1f, -0.13f)
                verticalLineTo(13f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                close()
            }
        }.build()
        return _WorkIq20!!
    }

@Suppress("ObjectPropertyName")
private var _WorkIq20: ImageVector? = null
