package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentBriefcase16: ImageVector
    get() {
        if (_DocumentBriefcase16 != null) {
            return _DocumentBriefcase16!!
        }
        _DocumentBriefcase16 = ImageVector.Builder(
            name = "DocumentBriefcase16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 4.5f)
                verticalLineTo(1f)
                horizontalLineTo(5.5f)
                curveTo(4.67f, 1f, 4f, 1.67f, 4f, 2.5f)
                verticalLineToRelative(2.55f)
                curveToRelative(0.16f, -0.03f, 0.33f, -0.05f, 0.5f, -0.05f)
                horizontalLineToRelative(2f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.46f, 2.04f)
                arcTo(2.5f, 2.5f, 0f, false, true, 11f, 9.5f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 0.56f, -0.19f, 1.08f, -0.5f, 1.5f)
                horizontalLineToRelative(2f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(6f)
                horizontalLineToRelative(-3.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 9f, 4.5f)
                close()
                moveToRelative(1f, 0f)
                verticalLineTo(1.25f)
                lineTo(13.75f, 5f)
                horizontalLineTo(10.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveToRelative(-7f, 3f)
                verticalLineTo(8f)
                horizontalLineToRelative(-0.5f)
                curveTo(1.67f, 8f, 1f, 8.67f, 1f, 9.5f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(6f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-4f)
                curveTo(10f, 8.67f, 9.33f, 8f, 8.5f, 8f)
                horizontalLineTo(8f)
                verticalLineToRelative(-0.5f)
                curveTo(8f, 6.67f, 7.33f, 6f, 6.5f, 6f)
                horizontalLineToRelative(-2f)
                curveTo(3.67f, 6f, 3f, 6.67f, 3f, 7.5f)
                close()
                moveTo(4.5f, 7f)
                horizontalLineToRelative(2f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(8f)
                horizontalLineTo(4f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
            }
        }.build()
        return _DocumentBriefcase16!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentBriefcase16: ImageVector? = null
