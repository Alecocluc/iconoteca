package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BorderAll20: ImageVector
    get() {
        if (_BorderAll20 != null) {
            return _BorderAll20!!
        }
        _BorderAll20 = ImageVector.Builder(
            name = "BorderAll20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.25f, 4.5f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(4.75f)
                verticalLineTo(4.5f)
                horizontalLineToRelative(-3f)
                close()
                moveToRelative(4.5f, 0f)
                verticalLineToRelative(4.75f)
                horizontalLineToRelative(4.75f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineToRelative(-3f)
                close()
                moveToRelative(4.75f, 6.25f)
                horizontalLineToRelative(-4.75f)
                verticalLineToRelative(4.75f)
                horizontalLineToRelative(3f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineToRelative(-3f)
                close()
                moveTo(9.25f, 15.5f)
                verticalLineToRelative(-4.75f)
                horizontalLineTo(4.5f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(3f)
                close()
                moveTo(3f, 6.25f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                horizontalLineToRelative(7.5f)
                curveTo(15.55f, 3f, 17f, 4.46f, 17f, 6.25f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineToRelative(-7.5f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 13.75f)
                verticalLineToRelative(-7.5f)
                close()
            }
        }.build()
        return _BorderAll20!!
    }

@Suppress("ObjectPropertyName")
private var _BorderAll20: ImageVector? = null
