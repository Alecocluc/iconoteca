package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowCounterclockwiseInfo32: ImageVector
    get() {
        if (_ArrowCounterclockwiseInfo32 != null) {
            return _ArrowCounterclockwiseInfo32!!
        }
        _ArrowCounterclockwiseInfo32 = ImageVector.Builder(
            name = "ArrowCounterclockwiseInfo32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(29f, 16.29f)
                arcToRelative(9f, 9f, 0f, false, false, -2.58f, -1.62f)
                arcTo(10.5f, 10.5f, 0f, false, false, 9.2f, 8f)
                horizontalLineToRelative(2.05f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineToRelative(-5f)
                curveTo(5.56f, 10.5f, 5f, 9.94f, 5f, 9.25f)
                verticalLineToRelative(-5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 2.5f, 0f)
                verticalLineToRelative(1.91f)
                arcTo(13f, 13f, 0f, false, true, 29f, 16.3f)
                close()
                moveTo(16f, 29f)
                horizontalLineToRelative(0.29f)
                arcToRelative(9f, 9f, 0f, false, true, -1.62f, -2.58f)
                arcToRelative(10.5f, 10.5f, 0f, false, true, -9.15f, -11.1f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -2.5f, -0.15f)
                lineTo(3f, 16f)
                arcToRelative(13f, 13f, 0f, false, false, 13f, 13f)
                close()
                moveToRelative(-0.5f, -6f)
                arcToRelative(7.5f, 7.5f, 0f, true, false, 15f, 0f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, -15f, 0f)
                close()
                moveToRelative(6.75f, 4.25f)
                verticalLineToRelative(-5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                close()
                moveTo(22f, 19f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0f)
                close()
            }
        }.build()
        return _ArrowCounterclockwiseInfo32!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowCounterclockwiseInfo32: ImageVector? = null
