package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Copy24: ImageVector
    get() {
        if (_Copy24 != null) {
            return _Copy24!!
        }
        _Copy24 = ImageVector.Builder(
            name = "Copy24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.5f, 13.75f)
                curveToRelative(0f, 2.35f, 1.9f, 4.25f, 4.25f, 4.25f)
                horizontalLineToRelative(1.74f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3.24f, 3f)
                horizontalLineToRelative(-5f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 17.75f)
                verticalLineToRelative(-7.5f)
                curveTo(3f, 8.45f, 4.46f, 7f, 6.25f, 7f)
                horizontalLineTo(8.5f)
                verticalLineToRelative(6.75f)
                close()
                moveTo(17.75f, 3f)
                curveTo(19.55f, 3f, 21f, 4.46f, 21f, 6.25f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineToRelative(-5f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3.25f, -3.25f)
                verticalLineToRelative(-7.5f)
                curveTo(9.5f, 4.45f, 10.96f, 3f, 12.75f, 3f)
                horizontalLineToRelative(5f)
                close()
            }
        }.build()
        return _Copy24!!
    }

@Suppress("ObjectPropertyName")
private var _Copy24: ImageVector? = null
