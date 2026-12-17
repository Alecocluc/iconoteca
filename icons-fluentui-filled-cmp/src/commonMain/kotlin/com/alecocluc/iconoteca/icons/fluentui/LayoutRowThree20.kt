package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LayoutRowThree20: ImageVector
    get() {
        if (_LayoutRowThree20 != null) {
            return _LayoutRowThree20!!
        }
        _LayoutRowThree20 = ImageVector.Builder(
            name = "LayoutRowThree20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 7f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(14f)
                close()
                moveTo(3f, 8f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(14f)
                verticalLineTo(8f)
                horizontalLineTo(3f)
                close()
                moveToRelative(0f, 6f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(14f)
                verticalLineToRelative(1f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                close()
            }
        }.build()
        return _LayoutRowThree20!!
    }

@Suppress("ObjectPropertyName")
private var _LayoutRowThree20: ImageVector? = null
