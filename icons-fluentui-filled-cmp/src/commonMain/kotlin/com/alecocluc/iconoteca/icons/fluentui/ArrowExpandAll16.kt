package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowExpandAll16: ImageVector
    get() {
        if (_ArrowExpandAll16 != null) {
            return _ArrowExpandAll16!!
        }
        _ArrowExpandAll16 = ImageVector.Builder(
            name = "ArrowExpandAll16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1f, 3.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(12.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(1.75f)
                arcTo(0.75f, 0.75f, 0f, false, true, 1f, 3.75f)
                close()
                moveToRelative(7f, 3f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-5.5f)
                arcTo(0.75f, 0.75f, 0f, false, true, 8f, 6.75f)
                close()
                moveToRelative(-1.22f, 5.03f)
                lineToRelative(-2f, 2f)
                curveToRelative(-0.3f, 0.3f, -0.77f, 0.3f, -1.06f, 0f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, -1.06f)
                lineToRelative(0.72f, 0.72f)
                verticalLineTo(6.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(4.69f)
                lineToRelative(0.72f, -0.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, 1.06f)
                close()
            }
        }.build()
        return _ArrowExpandAll16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowExpandAll16: ImageVector? = null
