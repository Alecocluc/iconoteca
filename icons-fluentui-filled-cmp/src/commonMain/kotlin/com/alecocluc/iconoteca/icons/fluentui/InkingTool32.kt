package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.InkingTool32: ImageVector
    get() {
        if (_InkingTool32 != null) {
            return _InkingTool32!!
        }
        _InkingTool32 = ImageVector.Builder(
            name = "InkingTool32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.02f, 2f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(0.81f)
                arcTo(1f, 1f, 0f, false, false, 2f, 5f)
                verticalLineToRelative(2f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(22f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(4.02f)
                close()
                moveToRelative(9f, 24f)
                curveToRelative(0.02f, 0.82f, 0.21f, 1.72f, 0.62f, 2.45f)
                curveToRelative(0.43f, 0.78f, 1.2f, 1.54f, 2.34f, 1.55f)
                horizontalLineToRelative(0.04f)
                curveToRelative(1.14f, -0.01f, 1.91f, -0.77f, 2.34f, -1.55f)
                curveToRelative(0.4f, -0.73f, 0.6f, -1.63f, 0.62f, -2.45f)
                horizontalLineToRelative(-5.96f)
                close()
                moveToRelative(6.94f, -3.1f)
                lineTo(25.48f, 12f)
                horizontalLineTo(6.52f)
                lineToRelative(5.51f, 10.9f)
                arcToRelative(2f, 2f, 0f, false, false, 1.79f, 1.1f)
                horizontalLineToRelative(4.36f)
                arcToRelative(2f, 2f, 0f, false, false, 1.78f, -1.1f)
                close()
            }
        }.build()
        return _InkingTool32!!
    }

@Suppress("ObjectPropertyName")
private var _InkingTool32: ImageVector? = null
