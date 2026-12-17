package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Link12: ImageVector
    get() {
        if (_Link12 != null) {
            return _Link12!!
        }
        _Link12 = ImageVector.Builder(
            name = "Link12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.5f, 5.2f)
                curveToRelative(0f, -1.5f, 1.2f, -2.7f, 2.7f, -2.7f)
                horizontalLineToRelative(0.05f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(4.2f)
                curveTo(3.54f, 4f, 3f, 4.54f, 3f, 5.2f)
                verticalLineToRelative(0.6f)
                curveTo(3f, 6.46f, 3.54f, 7f, 4.2f, 7f)
                horizontalLineToRelative(0.05f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(4.2f)
                arcToRelative(2.7f, 2.7f, 0f, false, true, -2.7f, -2.7f)
                verticalLineToRelative(-0.6f)
                close()
                moveToRelative(9f, 0f)
                curveToRelative(0f, -1.5f, -1.2f, -2.7f, -2.7f, -2.7f)
                horizontalLineToRelative(-0.05f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(0.05f)
                curveTo(8.46f, 4f, 9f, 4.54f, 9f, 5.2f)
                verticalLineToRelative(0.6f)
                curveTo(9f, 6.46f, 8.46f, 7f, 7.8f, 7f)
                horizontalLineToRelative(-0.05f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(0.05f)
                curveToRelative(1.5f, 0f, 2.7f, -1.2f, 2.7f, -2.7f)
                verticalLineToRelative(-0.6f)
                close()
                moveToRelative(-5.75f, -0.45f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-2.5f)
                close()
            }
        }.build()
        return _Link12!!
    }

@Suppress("ObjectPropertyName")
private var _Link12: ImageVector? = null
