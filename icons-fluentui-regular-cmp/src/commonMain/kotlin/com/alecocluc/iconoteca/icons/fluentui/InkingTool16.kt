package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.InkingTool16: ImageVector
    get() {
        if (_InkingTool16 != null) {
            return _InkingTool16!!
        }
        _InkingTool16 = ImageVector.Builder(
            name = "InkingTool16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(2f)
                curveTo(1f, 4.33f, 1.67f, 5f, 2.5f, 5f)
                horizontalLineToRelative(0.25f)
                lineToRelative(3.26f, 6.45f)
                arcToRelative(1f, 1f, 0f, false, false, 0.58f, 0.5f)
                curveToRelative(-0.12f, 0.62f, -0.11f, 1.23f, 0.02f, 1.74f)
                curveToRelative(0.17f, 0.64f, 0.6f, 1.31f, 1.4f, 1.31f)
                curveToRelative(0.78f, 0f, 1.22f, -0.67f, 1.39f, -1.31f)
                curveToRelative(0.13f, -0.5f, 0.14f, -1.12f, 0.02f, -1.74f)
                arcToRelative(1f, 1f, 0f, false, false, 0.56f, -0.5f)
                lineTo(13.25f, 5f)
                horizontalLineToRelative(0.25f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-11f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-2f)
                close()
                moveTo(3.87f, 5f)
                horizontalLineToRelative(8.26f)
                lineToRelative(-3.04f, 6f)
                horizontalLineTo(6.91f)
                lineTo(3.87f, 5f)
                close()
                moveToRelative(3.73f, 7f)
                horizontalLineToRelative(0.8f)
                curveToRelative(0.14f, 0.55f, 0.13f, 1.06f, 0.03f, 1.44f)
                curveToRelative(-0.13f, 0.48f, -0.33f, 0.56f, -0.43f, 0.56f)
                curveToRelative(-0.09f, 0f, -0.3f, -0.08f, -0.42f, -0.56f)
                curveToRelative(-0.1f, -0.38f, -0.1f, -0.9f, 0.02f, -1.44f)
                close()
            }
        }.build()
        return _InkingTool16!!
    }

@Suppress("ObjectPropertyName")
private var _InkingTool16: ImageVector? = null
