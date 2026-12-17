package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Library16: ImageVector
    get() {
        if (_Library16 != null) {
            return _Library16!!
        }
        _Library16 = ImageVector.Builder(
            name = "Library16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1f, 3.25f)
                curveTo(1f, 2.55f, 1.56f, 2f, 2.25f, 2f)
                horizontalLineToRelative(0.5f)
                curveTo(3.44f, 2f, 4f, 2.56f, 4f, 3.25f)
                verticalLineToRelative(9.5f)
                curveToRelative(0f, 0.69f, -0.56f, 1.24f, -1.25f, 1.24f)
                horizontalLineToRelative(-0.5f)
                curveTo(1.55f, 14f, 1f, 13.44f, 1f, 12.74f)
                verticalLineToRelative(-9.5f)
                close()
                moveTo(2.25f, 3f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.25f, 0.25f)
                verticalLineToRelative(9.5f)
                curveToRelative(0f, 0.13f, 0.11f, 0.24f, 0.25f, 0.24f)
                horizontalLineToRelative(0.5f)
                curveToRelative(0.14f, 0f, 0.25f, -0.1f, 0.25f, -0.25f)
                verticalLineToRelative(-9.5f)
                arcTo(0.25f, 0.25f, 0f, false, false, 2.75f, 3f)
                horizontalLineToRelative(-0.5f)
                close()
                moveTo(5f, 3.25f)
                curveTo(5f, 2.55f, 5.56f, 2f, 6.25f, 2f)
                horizontalLineToRelative(0.5f)
                curveToRelative(0.68f, 0f, 1.24f, 0.56f, 1.24f, 1.25f)
                verticalLineToRelative(9.5f)
                curveToRelative(0f, 0.69f, -0.56f, 1.24f, -1.24f, 1.24f)
                horizontalLineToRelative(-0.5f)
                curveTo(5.55f, 14f, 5f, 13.44f, 5f, 12.74f)
                verticalLineToRelative(-9.5f)
                close()
                moveTo(6.25f, 3f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.25f, 0.25f)
                verticalLineToRelative(9.5f)
                curveToRelative(0f, 0.13f, 0.1f, 0.24f, 0.25f, 0.24f)
                horizontalLineToRelative(0.5f)
                curveToRelative(0.13f, 0f, 0.24f, -0.1f, 0.24f, -0.25f)
                verticalLineToRelative(-9.5f)
                arcTo(0.25f, 0.25f, 0f, false, false, 6.75f, 3f)
                horizontalLineToRelative(-0.5f)
                close()
                moveToRelative(5.72f, 1.78f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.57f, -0.72f)
                lineToRelative(-0.58f, 0.2f)
                curveToRelative(-0.67f, 0.24f, -1.01f, 1f, -0.75f, 1.65f)
                lineToRelative(2.94f, 7.3f)
                curveToRelative(0.25f, 0.63f, 0.94f, 0.94f, 1.57f, 0.72f)
                lineToRelative(0.58f, -0.2f)
                curveToRelative(0.68f, -0.24f, 1.02f, -0.99f, 0.75f, -1.65f)
                lineToRelative(-2.94f, -7.3f)
                close()
                moveTo(10.73f, 5f)
                curveToRelative(0.13f, -0.05f, 0.27f, 0.02f, 0.32f, 0.14f)
                lineToRelative(2.93f, 7.3f)
                arcToRelative(0.25f, 0.25f, 0f, false, true, -0.15f, 0.33f)
                lineToRelative(-0.58f, 0.2f)
                arcToRelative(0.25f, 0.25f, 0f, false, true, -0.31f, -0.14f)
                lineTo(10f, 5.54f)
                arcToRelative(0.25f, 0.25f, 0f, false, true, 0.15f, -0.33f)
                lineToRelative(0.58f, -0.2f)
                close()
            }
        }.build()
        return _Library16!!
    }

@Suppress("ObjectPropertyName")
private var _Library16: ImageVector? = null
