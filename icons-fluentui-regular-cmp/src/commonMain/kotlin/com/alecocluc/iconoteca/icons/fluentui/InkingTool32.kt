package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.InkingTool32: ImageVector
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
                moveTo(4.02f, 2.95f)
                arcToRelative(1f, 1f, 0f, false, false, -2f, 0f)
                verticalLineToRelative(4f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(0.46f)
                lineToRelative(6.55f, 12.95f)
                arcToRelative(2f, 2f, 0f, false, false, 1.11f, 0.98f)
                curveToRelative(-0.07f, 0.62f, -0.12f, 1.33f, -0.12f, 1.97f)
                curveToRelative(0f, 0.86f, 0.19f, 1.82f, 0.62f, 2.6f)
                reflectiveCurveTo(14.84f, 30f, 15.98f, 30f)
                horizontalLineToRelative(0.04f)
                curveToRelative(1.14f, -0.01f, 1.91f, -0.77f, 2.34f, -1.55f)
                curveToRelative(0.43f, -0.78f, 0.62f, -1.74f, 0.62f, -2.6f)
                arcToRelative(17.47f, 17.47f, 0f, false, false, -0.12f, -1.97f)
                arcToRelative(2f, 2f, 0f, false, false, 1.1f, -0.98f)
                lineToRelative(6.56f, -12.95f)
                horizontalLineToRelative(0.5f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineToRelative(-4f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineToRelative(-22f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineToRelative(-4f)
                close()
                moveTo(16.86f, 24f)
                arcToRelative(14.26f, 14.26f, 0f, false, true, 0.12f, 1.85f)
                curveToRelative(0f, 0.6f, -0.14f, 1.21f, -0.37f, 1.64f)
                curveToRelative(-0.23f, 0.41f, -0.44f, 0.5f, -0.61f, 0.51f)
                curveToRelative(-0.17f, 0f, -0.38f, -0.1f, -0.6f, -0.5f)
                arcToRelative(3.58f, 3.58f, 0f, false, true, -0.38f, -1.65f)
                curveToRelative(0f, -0.54f, 0.04f, -1.17f, 0.11f, -1.73f)
                lineToRelative(0.01f, -0.12f)
                horizontalLineToRelative(1.72f)
                close()
                moveToRelative(7.42f, -14.05f)
                lineTo(18.18f, 22f)
                horizontalLineToRelative(-4.36f)
                lineTo(7.72f, 9.95f)
                horizontalLineToRelative(16.56f)
                close()
            }
        }.build()
        return _InkingTool32!!
    }

@Suppress("ObjectPropertyName")
private var _InkingTool32: ImageVector? = null
