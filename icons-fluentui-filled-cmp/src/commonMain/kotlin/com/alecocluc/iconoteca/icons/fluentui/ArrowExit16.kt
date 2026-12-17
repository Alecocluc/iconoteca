package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowExit16: ImageVector
    get() {
        if (_ArrowExit16 != null) {
            return _ArrowExit16!!
        }
        _ArrowExit16 = ImageVector.Builder(
            name = "ArrowExit16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.25f, 1.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 1.5f, 4.25f)
                verticalLineToRelative(7.5f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, 2.75f, 2.75f)
                horizontalLineToRelative(6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-6f)
                curveTo(3.56f, 13f, 3f, 12.44f, 3f, 11.75f)
                verticalLineToRelative(-7.5f)
                curveTo(3f, 3.56f, 3.56f, 3f, 4.25f, 3f)
                horizontalLineToRelative(6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-6f)
                close()
                moveToRelative(7.78f, 3.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(1.47f, 1.47f)
                horizontalLineTo(6.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(5.69f)
                lineToRelative(-1.47f, 1.47f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, 1.06f)
                lineToRelative(2.75f, -2.75f)
                curveToRelative(0.3f, -0.3f, 0.3f, -0.77f, 0f, -1.06f)
                lineToRelative(-2.75f, -2.75f)
                close()
            }
        }.build()
        return _ArrowExit16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowExit16: ImageVector? = null
