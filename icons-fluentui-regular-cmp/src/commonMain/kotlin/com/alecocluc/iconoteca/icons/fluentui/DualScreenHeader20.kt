package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DualScreenHeader20: ImageVector
    get() {
        if (_DualScreenHeader20 != null) {
            return _DualScreenHeader20!!
        }
        _DualScreenHeader20 = ImageVector.Builder(
            name = "DualScreenHeader20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 6f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(12f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(6f)
                close()
                moveToRelative(7.5f, 9f)
                verticalLineTo(7f)
                horizontalLineTo(3f)
                verticalLineToRelative(7f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(5.5f)
                close()
                moveToRelative(1f, -8f)
                verticalLineToRelative(8f)
                horizontalLineTo(16f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(7f)
                horizontalLineToRelative(-6.5f)
                close()
            }
        }.build()
        return _DualScreenHeader20!!
    }

@Suppress("ObjectPropertyName")
private var _DualScreenHeader20: ImageVector? = null
