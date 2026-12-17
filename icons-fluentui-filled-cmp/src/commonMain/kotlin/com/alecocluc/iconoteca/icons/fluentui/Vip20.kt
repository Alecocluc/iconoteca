package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Vip20: ImageVector
    get() {
        if (_Vip20 != null) {
            return _Vip20!!
        }
        _Vip20 = ImageVector.Builder(
            name = "Vip20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 4f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(6f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineTo(5f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineTo(7f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(10f)
                close()
                moveTo(8.67f, 7.03f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.64f, 0.3f)
                lineTo(6.5f, 11.7f)
                lineTo(4.97f, 7.33f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.94f, 0.34f)
                lineToRelative(1.67f, 4.76f)
                arcToRelative(0.85f, 0.85f, 0f, false, false, 1.6f, 0f)
                lineToRelative(1.67f, -4.76f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.3f, -0.64f)
                close()
                moveTo(10.5f, 7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
                moveToRelative(2f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(11f)
                horizontalLineToRelative(1f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                horizontalLineToRelative(-1.5f)
                close()
                moveTo(14f, 8f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-1f)
                verticalLineTo(8f)
                horizontalLineToRelative(1f)
                close()
            }
        }.build()
        return _Vip20!!
    }

@Suppress("ObjectPropertyName")
private var _Vip20: ImageVector? = null
