package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LayoutColumnTwoEdit32: ImageVector
    get() {
        if (_LayoutColumnTwoEdit32 != null) {
            return _LayoutColumnTwoEdit32!!
        }
        _LayoutColumnTwoEdit32 = ImageVector.Builder(
            name = "LayoutColumnTwoEdit32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(25.57f, 16.35f)
                arcToRelative(2.88f, 2.88f, 0f, true, true, 4.07f, 4.07f)
                lineToRelative(-8.6f, 8.55f)
                curveToRelative(-0.36f, 0.35f, -0.8f, 0.6f, -1.27f, 0.72f)
                lineToRelative(-3.02f, 0.78f)
                arcToRelative(1f, 1f, 0f, false, true, -1.22f, -1.22f)
                lineToRelative(0.79f, -3.05f)
                curveToRelative(0.12f, -0.46f, 0.35f, -0.88f, 0.68f, -1.21f)
                lineToRelative(8.57f, -8.64f)
                close()
                moveTo(24.5f, 3f)
                arcTo(4.5f, 4.5f, 0f, false, true, 29f, 7.5f)
                verticalLineToRelative(6.72f)
                arcToRelative(4.4f, 4.4f, 0f, false, false, -2f, -0.18f)
                verticalLineTo(7.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 24.5f, 5f)
                horizontalLineTo(17f)
                verticalLineToRelative(17.87f)
                lineToRelative(-1.05f, 1.06f)
                curveToRelative(-0.42f, 0.43f, -0.74f, 0.93f, -0.95f, 1.49f)
                verticalLineTo(5f)
                horizontalLineTo(7.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5f, 7.5f)
                verticalLineToRelative(17f)
                arcTo(2.5f, 2.5f, 0f, false, false, 7.5f, 27f)
                horizontalLineToRelative(7.07f)
                lineToRelative(-0.49f, 1.87f)
                lineToRelative(-0.03f, 0.13f)
                horizontalLineTo(7.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 3f, 24.5f)
                verticalLineToRelative(-17f)
                arcTo(4.5f, 4.5f, 0f, false, true, 7.5f, 3f)
                horizontalLineToRelative(17f)
                close()
            }
        }.build()
        return _LayoutColumnTwoEdit32!!
    }

@Suppress("ObjectPropertyName")
private var _LayoutColumnTwoEdit32: ImageVector? = null
