package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Trophy48: ImageVector
    get() {
        if (_Trophy48 != null) {
            return _Trophy48!!
        }
        _Trophy48 = ImageVector.Builder(
            name = "Trophy48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 8f)
                curveToRelative(0.14f, -2.23f, 1.99f, -4f, 4.25f, -4f)
                horizontalLineToRelative(15.5f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, 4.24f, 4f)
                horizontalLineToRelative(3.26f)
                arcTo(2.75f, 2.75f, 0f, false, true, 42f, 10.75f)
                verticalLineToRelative(6.38f)
                curveToRelative(0f, 3.62f, -2.81f, 6.6f, -6.37f, 6.85f)
                arcToRelative(12.01f, 12.01f, 0f, false, true, -10.38f, 8.96f)
                verticalLineToRelative(3.56f)
                horizontalLineTo(31f)
                arcToRelative(5f, 5f, 0f, false, true, 5f, 5f)
                verticalLineToRelative(0.5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(14f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineToRelative(-0.5f)
                arcToRelative(5f, 5f, 0f, false, true, 5f, -5f)
                horizontalLineToRelative(5.75f)
                verticalLineToRelative(-3.56f)
                arcToRelative(12.01f, 12.01f, 0f, false, true, -10.38f, -8.96f)
                arcTo(6.88f, 6.88f, 0f, false, true, 6f, 17.12f)
                verticalLineToRelative(-6.37f)
                arcTo(2.75f, 2.75f, 0f, false, true, 8.75f, 8f)
                horizontalLineToRelative(3.26f)
                close()
                moveToRelative(0f, 2.5f)
                horizontalLineTo(8.75f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.25f, 0.25f)
                verticalLineToRelative(6.38f)
                curveTo(8.5f, 19.23f, 10f, 21f, 12f, 21.4f)
                verticalLineTo(10.5f)
                close()
                moveToRelative(24f, 10.91f)
                curveToRelative(2f, -0.4f, 3.5f, -2.17f, 3.5f, -4.29f)
                verticalLineToRelative(-6.37f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.25f, -0.25f)
                horizontalLineTo(36f)
                verticalLineToRelative(10.91f)
                close()
            }
        }.build()
        return _Trophy48!!
    }

@Suppress("ObjectPropertyName")
private var _Trophy48: ImageVector? = null
