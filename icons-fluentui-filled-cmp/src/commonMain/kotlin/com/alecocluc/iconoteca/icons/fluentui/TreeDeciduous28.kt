package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TreeDeciduous28: ImageVector
    get() {
        if (_TreeDeciduous28 != null) {
            return _TreeDeciduous28!!
        }
        _TreeDeciduous28 = ImageVector.Builder(
            name = "TreeDeciduous28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.21f, 5.56f)
                arcToRelative(5f, 5f, 0f, false, true, 9.58f, 0f)
                arcToRelative(5f, 5f, 0f, false, true, 4.02f, 6.3f)
                arcTo(5f, 5f, 0f, false, true, 20f, 21f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(3f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineToRelative(-2f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineToRelative(-3f)
                horizontalLineTo(8f)
                arcToRelative(5f, 5f, 0f, false, true, -2.81f, -9.14f)
                arcToRelative(5f, 5f, 0f, false, true, 4.02f, -6.3f)
                close()
                moveTo(12.5f, 24f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(3f)
                close()
            }
        }.build()
        return _TreeDeciduous28!!
    }

@Suppress("ObjectPropertyName")
private var _TreeDeciduous28: ImageVector? = null
