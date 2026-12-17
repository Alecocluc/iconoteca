package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.EraserTool24: ImageVector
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
                moveTo(3.75f, 2f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineTo(7f)
                horizontalLineToRelative(15f)
                verticalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(14.5f)
                arcTo(4.75f, 4.75f, 0f, false, true, 16.25f, 22f)
                horizontalLineToRelative(-8.5f)
                arcTo(4.75f, 4.75f, 0f, false, true, 3f, 17.25f)
                verticalLineTo(2.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveTo(19.5f, 8.5f)
                horizontalLineToRelative(-15f)
                verticalLineTo(12f)
                horizontalLineToRelative(15f)
                verticalLineTo(8.5f)
                close()
                moveToRelative(-15f, 8.75f)
                curveToRelative(0f, 1.8f, 1.46f, 3.25f, 3.25f, 3.25f)
                horizontalLineToRelative(8.5f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineTo(13.5f)
                horizontalLineToRelative(-15f)
                verticalLineToRelative(3.75f)
                close()
            }
        }.build()
        return _EraserTool24!!
    }

@Suppress("ObjectPropertyName")
private var _EraserTool24: ImageVector? = null
