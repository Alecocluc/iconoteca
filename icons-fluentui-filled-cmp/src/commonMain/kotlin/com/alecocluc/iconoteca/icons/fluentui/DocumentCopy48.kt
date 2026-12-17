package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentCopy48: ImageVector
    get() {
        if (_DocumentCopy48 != null) {
            return _DocumentCopy48!!
        }
        _DocumentCopy48 = ImageVector.Builder(
            name = "DocumentCopy48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(25f, 14.75f)
                verticalLineTo(5f)
                horizontalLineToRelative(-6.75f)
                arcTo(4.25f, 4.25f, 0f, false, false, 14f, 9.25f)
                verticalLineToRelative(24.5f)
                curveTo(14f, 36.1f, 15.9f, 38f, 18.25f, 38f)
                horizontalLineToRelative(16.5f)
                curveTo(37.1f, 38f, 39f, 36.1f, 39f, 33.75f)
                verticalLineTo(19f)
                horizontalLineToRelative(-9.75f)
                arcTo(4.25f, 4.25f, 0f, false, true, 25f, 14.75f)
                close()
                moveToRelative(2.5f, 0f)
                verticalLineTo(5.5f)
                lineToRelative(11f, 11f)
                horizontalLineToRelative(-9.25f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                close()
                moveTo(9f, 13.7f)
                arcToRelative(4f, 4f, 0f, false, true, 2.5f, -3.7f)
                verticalLineToRelative(23.75f)
                arcToRelative(6.75f, 6.75f, 0f, false, false, 6.75f, 6.75f)
                horizontalLineToRelative(15.76f)
                arcTo(4f, 4f, 0f, false, true, 30.3f, 43f)
                horizontalLineTo(18.25f)
                arcTo(9.25f, 9.25f, 0f, false, true, 9f, 33.75f)
                verticalLineTo(13.7f)
                close()
            }
        }.build()
        return _DocumentCopy48!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentCopy48: ImageVector? = null
