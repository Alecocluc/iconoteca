package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WindowNew48: ImageVector
    get() {
        if (_WindowNew48 != null) {
            return _WindowNew48!!
        }
        _WindowNew48 = ImageVector.Builder(
            name = "WindowNew48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(35.75f, 6f)
                curveTo(39.2f, 6f, 42f, 8.8f, 42f, 12.25f)
                verticalLineToRelative(18.5f)
                curveToRelative(0f, 3.06f, -2.2f, 5.6f, -5.1f, 6.14f)
                arcTo(6.25f, 6.25f, 0f, false, true, 30.74f, 42f)
                horizontalLineToRelative(-14.5f)
                arcTo(10.25f, 10.25f, 0f, false, true, 6f, 31.75f)
                verticalLineToRelative(-14.5f)
                curveToRelative(0f, -3.06f, 2.2f, -5.6f, 5.1f, -6.14f)
                arcTo(6.25f, 6.25f, 0f, false, true, 17.26f, 6f)
                horizontalLineToRelative(18.5f)
                close()
                moveTo(11f, 13.71f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -2.5f, 3.54f)
                verticalLineToRelative(14.5f)
                arcToRelative(7.75f, 7.75f, 0f, false, false, 7.75f, 7.75f)
                horizontalLineToRelative(14.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 3.54f, -2.5f)
                horizontalLineTo(17.25f)
                arcTo(6.25f, 6.25f, 0f, false, true, 11f, 30.75f)
                verticalLineTo(13.71f)
                close()
                moveToRelative(12.25f, 0.29f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(6.48f)
                lineTo(19.37f, 26.87f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.76f, 1.76f)
                lineTo(31.5f, 18.27f)
                verticalLineToRelative(6.48f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 2.5f, 0f)
                verticalLineToRelative(-9.5f)
                curveToRelative(0f, -0.69f, -0.56f, -1.25f, -1.25f, -1.25f)
                horizontalLineToRelative(-9.5f)
                close()
            }
        }.build()
        return _WindowNew48!!
    }

@Suppress("ObjectPropertyName")
private var _WindowNew48: ImageVector? = null
