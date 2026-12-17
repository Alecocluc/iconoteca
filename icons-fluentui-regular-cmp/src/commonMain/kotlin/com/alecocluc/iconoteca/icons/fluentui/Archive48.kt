package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Archive48: ImageVector
    get() {
        if (_Archive48 != null) {
            return _Archive48!!
        }
        _Archive48 = ImageVector.Builder(
            name = "Archive48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(37.75f, 6f)
                curveTo(40.1f, 6f, 42f, 7.9f, 42f, 10.25f)
                verticalLineToRelative(3.5f)
                curveToRelative(0f, 1.52f, -0.8f, 2.85f, -2f, 3.6f)
                verticalLineToRelative(18.4f)
                curveTo(40f, 39.2f, 37.2f, 42f, 33.75f, 42f)
                horizontalLineToRelative(-19.5f)
                arcTo(6.25f, 6.25f, 0f, false, true, 8f, 35.75f)
                verticalLineToRelative(-18.4f)
                curveToRelative(-1.2f, -0.75f, -2f, -2.08f, -2f, -3.6f)
                verticalLineToRelative(-3.5f)
                curveTo(6f, 7.9f, 7.9f, 6f, 10.25f, 6f)
                horizontalLineToRelative(27.5f)
                close()
                moveTo(10.5f, 35.75f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 3.75f, 3.75f)
                horizontalLineToRelative(19.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 3.75f, -3.75f)
                verticalLineTo(18f)
                horizontalLineToRelative(-27f)
                verticalLineToRelative(17.75f)
                close()
                moveTo(27.75f, 22f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineToRelative(-7.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, -2.5f)
                horizontalLineToRelative(7.5f)
                close()
                moveTo(10.25f, 8.5f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineToRelative(3.5f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(27.5f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineToRelative(-3.5f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineToRelative(-27.5f)
                close()
            }
        }.build()
        return _Archive48!!
    }

@Suppress("ObjectPropertyName")
private var _Archive48: ImageVector? = null
