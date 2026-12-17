package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Library16: ImageVector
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
                moveTo(2.25f, 2f)
                curveTo(1.55f, 2f, 1f, 2.56f, 1f, 3.25f)
                verticalLineToRelative(9.5f)
                curveToRelative(0f, 0.68f, 0.56f, 1.24f, 1.25f, 1.24f)
                horizontalLineToRelative(0.5f)
                curveTo(3.44f, 14f, 4f, 13.43f, 4f, 12.74f)
                verticalLineToRelative(-9.5f)
                curveTo(4f, 2.57f, 3.44f, 2f, 2.75f, 2f)
                horizontalLineToRelative(-0.5f)
                close()
                moveToRelative(4f, 0f)
                curveTo(5.55f, 2f, 5f, 2.56f, 5f, 3.25f)
                verticalLineToRelative(9.5f)
                curveToRelative(0f, 0.68f, 0.56f, 1.24f, 1.25f, 1.24f)
                horizontalLineToRelative(0.5f)
                curveToRelative(0.69f, 0f, 1.24f, -0.56f, 1.24f, -1.25f)
                verticalLineToRelative(-9.5f)
                curveTo(8f, 2.57f, 7.44f, 2f, 6.75f, 2f)
                horizontalLineToRelative(-0.5f)
                close()
                moveToRelative(5.72f, 2.78f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.57f, -0.72f)
                lineToRelative(-0.58f, 0.2f)
                curveToRelative(-0.67f, 0.24f, -1.01f, 1f, -0.75f, 1.65f)
                lineToRelative(2.94f, 7.3f)
                curveToRelative(0.25f, 0.63f, 0.94f, 0.94f, 1.57f, 0.72f)
                lineToRelative(0.58f, -0.2f)
                curveToRelative(0.68f, -0.24f, 1.02f, -0.99f, 0.75f, -1.65f)
                lineToRelative(-2.94f, -7.3f)
                close()
            }
        }.build()
        return _Library16!!
    }

@Suppress("ObjectPropertyName")
private var _Library16: ImageVector? = null
