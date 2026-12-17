package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowCollapseAll16: ImageVector
    get() {
        if (_ArrowCollapseAll16 != null) {
            return _ArrowCollapseAll16!!
        }
        _ArrowCollapseAll16 = ImageVector.Builder(
            name = "ArrowCollapseAll16",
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
                moveToRelative(-3.22f, -0.53f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 0f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, 1.06f)
                lineToRelative(0.72f, -0.72f)
                verticalLineToRelative(4.69f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(8.56f)
                lineToRelative(0.72f, 0.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineToRelative(-2f, -2f)
                close()
            }
        }.build()
        return _ArrowCollapseAll16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowCollapseAll16: ImageVector? = null
