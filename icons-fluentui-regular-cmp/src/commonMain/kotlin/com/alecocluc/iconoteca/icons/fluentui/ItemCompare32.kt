package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ItemCompare32: ImageVector
    get() {
        if (_ItemCompare32 != null) {
            return _ItemCompare32!!
        }
        _ItemCompare32 = ImageVector.Builder(
            name = "ItemCompare32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 3f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(24f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
                moveToRelative(-6.25f, 7f)
                curveToRelative(1.8f, 0f, 3.25f, 1.46f, 3.25f, 3.25f)
                verticalLineToRelative(5.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineToRelative(-5.5f)
                arcTo(3.25f, 3.25f, 0f, false, true, 1f, 18.75f)
                verticalLineToRelative(-5.5f)
                curveTo(1f, 11.45f, 2.46f, 10f, 4.25f, 10f)
                horizontalLineToRelative(5.5f)
                close()
                moveToRelative(18f, 0f)
                curveToRelative(1.8f, 0f, 3.25f, 1.46f, 3.25f, 3.25f)
                verticalLineToRelative(5.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineToRelative(-5.5f)
                arcTo(3.25f, 3.25f, 0f, false, true, 19f, 18.75f)
                verticalLineToRelative(-5.5f)
                curveToRelative(0f, -1.8f, 1.46f, -3.25f, 3.25f, -3.25f)
                horizontalLineToRelative(5.5f)
                close()
                moveToRelative(-23.5f, 2f)
                curveTo(3.56f, 12f, 3f, 12.56f, 3f, 13.25f)
                verticalLineToRelative(5.5f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(5.5f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineToRelative(-5.5f)
                curveToRelative(0f, -0.69f, -0.56f, -1.25f, -1.25f, -1.25f)
                horizontalLineToRelative(-5.5f)
                close()
                moveToRelative(18f, 0f)
                curveToRelative(-0.69f, 0f, -1.25f, 0.56f, -1.25f, 1.25f)
                verticalLineToRelative(5.5f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(5.5f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineToRelative(-5.5f)
                curveToRelative(0f, -0.69f, -0.56f, -1.25f, -1.25f, -1.25f)
                horizontalLineToRelative(-5.5f)
                close()
            }
        }.build()
        return _ItemCompare32!!
    }

@Suppress("ObjectPropertyName")
private var _ItemCompare32: ImageVector? = null
