package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LayoutColumnThree24: ImageVector
    get() {
        if (_LayoutColumnThree24 != null) {
            return _LayoutColumnThree24!!
        }
        _LayoutColumnThree24 = ImageVector.Builder(
            name = "LayoutColumnThree24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.5f, 21f)
                horizontalLineToRelative(5f)
                verticalLineTo(3f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(18f)
                close()
                moveTo(8f, 3f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, false, 3f, 6.25f)
                verticalLineToRelative(11.5f)
                curveTo(3f, 19.55f, 4.46f, 21f, 6.25f, 21f)
                horizontalLineTo(8f)
                verticalLineTo(3f)
                close()
                moveToRelative(9.75f, 18f)
                horizontalLineTo(16f)
                verticalLineTo(3f)
                horizontalLineToRelative(1.75f)
                curveTo(19.55f, 3f, 21f, 4.46f, 21f, 6.25f)
                verticalLineToRelative(11.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                close()
            }
        }.build()
        return _LayoutColumnThree24!!
    }

@Suppress("ObjectPropertyName")
private var _LayoutColumnThree24: ImageVector? = null
