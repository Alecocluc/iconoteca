package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Stream20: ImageVector
    get() {
        if (_Stream20 != null) {
            return _Stream20!!
        }
        _Stream20 = ImageVector.Builder(
            name = "Stream20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.5f, 9.25f)
                arcToRelative(5.75f, 5.75f, 0f, false, true, 5.75f, -5.75f)
                horizontalLineToRelative(0.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-0.5f)
                curveTo(9.25f, 2f, 6f, 5.25f, 6f, 9.25f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineToRelative(-2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(2.5f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineToRelative(-1f)
                close()
                moveToRelative(6.25f, -3f)
                arcTo(3.25f, 3.25f, 0f, false, false, 10.5f, 9.5f)
                verticalLineToRelative(1f)
                arcToRelative(4.75f, 4.75f, 0f, false, true, -4.75f, 4.75f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(3f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineToRelative(-1f)
                arcToRelative(4.75f, 4.75f, 0f, false, true, 4.75f, -4.75f)
                horizontalLineToRelative(3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-3.5f)
                close()
                moveToRelative(0.5f, 2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 4f, -3.25f, 7.25f, -7.25f, 7.25f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(0.5f)
                arcTo(5.75f, 5.75f, 0f, false, false, 12f, 10.75f)
                verticalLineToRelative(-1f)
                curveToRelative(0f, -1.24f, 1f, -2.25f, 2.25f, -2.25f)
                horizontalLineToRelative(3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-3f)
                close()
            }
        }.build()
        return _Stream20!!
    }

@Suppress("ObjectPropertyName")
private var _Stream20: ImageVector? = null
