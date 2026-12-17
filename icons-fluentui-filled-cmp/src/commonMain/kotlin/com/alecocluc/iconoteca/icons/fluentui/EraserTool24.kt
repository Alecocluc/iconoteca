package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.EraserTool24: ImageVector
    get() {
        if (_EraserTool24 != null) {
            return _EraserTool24!!
        }
        _EraserTool24 = ImageVector.Builder(
            name = "EraserTool24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(14.5f)
                arcTo(4.75f, 4.75f, 0f, false, false, 7.75f, 22f)
                horizontalLineToRelative(8.5f)
                arcTo(4.75f, 4.75f, 0f, false, false, 21f, 17.25f)
                verticalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineTo(7f)
                horizontalLineToRelative(-15f)
                verticalLineTo(2.75f)
                close()
                moveToRelative(0f, 5.75f)
                horizontalLineToRelative(15f)
                verticalLineTo(12f)
                horizontalLineToRelative(-15f)
                verticalLineTo(8.5f)
                close()
            }
        }.build()
        return _EraserTool24!!
    }

@Suppress("ObjectPropertyName")
private var _EraserTool24: ImageVector? = null
