package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DualScreenHeader20: ImageVector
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
                moveTo(16f, 16f)
                horizontalLineToRelative(-5.5f)
                verticalLineTo(8f)
                horizontalLineTo(18f)
                verticalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                close()
                moveToRelative(2f, -9f)
                verticalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineToRelative(-5.5f)
                verticalLineToRelative(3f)
                horizontalLineTo(18f)
                close()
                moveTo(9.5f, 7f)
                verticalLineTo(4f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(7.5f)
                close()
                moveTo(2f, 8f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(5.5f)
                verticalLineTo(8f)
                horizontalLineTo(2f)
                close()
            }
        }.build()
        return _DualScreenHeader20!!
    }

@Suppress("ObjectPropertyName")
private var _DualScreenHeader20: ImageVector? = null
