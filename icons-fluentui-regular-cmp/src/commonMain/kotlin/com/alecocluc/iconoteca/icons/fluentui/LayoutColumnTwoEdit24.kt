package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LayoutColumnTwoEdit24: ImageVector
    get() {
        if (_LayoutColumnTwoEdit24 != null) {
            return _LayoutColumnTwoEdit24!!
        }
        _LayoutColumnTwoEdit24 = ImageVector.Builder(
            name = "LayoutColumnTwoEdit24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.1f, 12.67f)
                arcToRelative(2.29f, 2.29f, 0f, false, true, 3.23f, 3.23f)
                lineToRelative(-5.9f, 5.9f)
                curveToRelative(-0.34f, 0.35f, -0.78f, 0.6f, -1.25f, 0.71f)
                lineToRelative(-1.83f, 0.46f)
                curveToRelative(-0.8f, 0.2f, -1.52f, -0.52f, -1.32f, -1.32f)
                lineToRelative(0.46f, -1.83f)
                curveToRelative(0.12f, -0.47f, 0.36f, -0.9f, 0.7f, -1.25f)
                lineToRelative(5.91f, -5.9f)
                close()
                moveTo(17.75f, 3f)
                curveTo(19.55f, 3f, 21f, 4.46f, 21f, 6.25f)
                verticalLineToRelative(4.76f)
                arcToRelative(3.3f, 3.3f, 0f, false, false, -1.5f, 0.22f)
                verticalLineTo(6.25f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(13.1f)
                lineToRelative(-0.26f, 0.27f)
                curveToRelative(-0.47f, 0.47f, -0.8f, 1.06f, -0.97f, 1.7f)
                lineTo(11.17f, 21f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 17.75f)
                verticalLineTo(6.25f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                horizontalLineToRelative(11.5f)
                close()
                moveTo(6.25f, 4.5f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineToRelative(11.5f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(-15f)
                horizontalLineToRelative(-5f)
                close()
            }
        }.build()
        return _LayoutColumnTwoEdit24!!
    }

@Suppress("ObjectPropertyName")
private var _LayoutColumnTwoEdit24: ImageVector? = null
