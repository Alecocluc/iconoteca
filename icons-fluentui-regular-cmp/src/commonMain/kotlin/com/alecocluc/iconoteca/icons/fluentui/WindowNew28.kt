package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WindowNew28: ImageVector
    get() {
        if (_WindowNew28 != null) {
            return _WindowNew28!!
        }
        _WindowNew28 = ImageVector.Builder(
            name = "WindowNew28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.25f, 3f)
                arcTo(3.75f, 3.75f, 0f, false, true, 25f, 6.75f)
                verticalLineToRelative(11.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -3.06f, 3.69f)
                arcTo(3.75f, 3.75f, 0f, false, true, 18.25f, 25f)
                horizontalLineToRelative(-9f)
                arcTo(6.25f, 6.25f, 0f, false, true, 3f, 18.75f)
                verticalLineToRelative(-9f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 3.06f, -3.69f)
                arcTo(3.75f, 3.75f, 0f, false, true, 9.75f, 3f)
                horizontalLineToRelative(11.5f)
                close()
                moveTo(6f, 7.63f)
                curveToRelative(-0.87f, 0.31f, -1.5f, 1.14f, -1.5f, 2.12f)
                verticalLineToRelative(9f)
                arcToRelative(4.75f, 4.75f, 0f, false, false, 4.75f, 4.75f)
                horizontalLineToRelative(9f)
                curveToRelative(0.98f, 0f, 1.81f, -0.63f, 2.12f, -1.5f)
                horizontalLineTo(9.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 6f, 18.25f)
                verticalLineTo(7.63f)
                close()
                moveTo(9.75f, 4.5f)
                curveToRelative(-1.24f, 0f, -2.25f, 1f, -2.25f, 2.25f)
                verticalLineToRelative(11.5f)
                curveToRelative(0f, 1.24f, 1f, 2.25f, 2.25f, 2.25f)
                horizontalLineToRelative(11.5f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineTo(6.75f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                horizontalLineTo(9.75f)
                close()
                moveToRelative(9.5f, 3.5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-4.19f)
                lineToRelative(-6.22f, 6.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, -1.06f)
                lineToRelative(6.22f, -6.22f)
                horizontalLineToRelative(-4.19f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(6f)
                close()
            }
        }.build()
        return _WindowNew28!!
    }

@Suppress("ObjectPropertyName")
private var _WindowNew28: ImageVector? = null
