package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowExit28: ImageVector
    get() {
        if (_ArrowExit28 != null) {
            return _ArrowExit28!!
        }
        _ArrowExit28 = ImageVector.Builder(
            name = "ArrowExit28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.75f, 3f)
                arcTo(3.75f, 3.75f, 0f, false, false, 3f, 6.75f)
                verticalLineToRelative(14.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 6.75f, 25f)
                horizontalLineToRelative(10.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(6.75f)
                curveToRelative(-1.24f, 0f, -2.25f, -1f, -2.25f, -2.25f)
                verticalLineTo(6.75f)
                curveToRelative(0f, -1.24f, 1f, -2.25f, 2.25f, -2.25f)
                horizontalLineToRelative(10.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(6.75f)
                close()
                moveToRelative(13.53f, 4.97f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(4.22f, 4.22f)
                horizontalLineTo(9.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(13.69f)
                lineToRelative(-4.22f, 4.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, 1.06f)
                lineToRelative(5.5f, -5.5f)
                curveToRelative(0.3f, -0.3f, 0.3f, -0.77f, 0f, -1.06f)
                lineToRelative(-5.5f, -5.5f)
                close()
            }
        }.build()
        return _ArrowExit28!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowExit28: ImageVector? = null
