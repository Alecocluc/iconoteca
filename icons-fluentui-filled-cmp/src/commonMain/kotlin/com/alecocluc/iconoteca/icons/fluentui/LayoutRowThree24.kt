package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LayoutRowThree24: ImageVector
    get() {
        if (_LayoutRowThree24 != null) {
            return _LayoutRowThree24!!
        }
        _LayoutRowThree24 = ImageVector.Builder(
            name = "LayoutRowThree24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 14.5f)
                verticalLineToRelative(-5f)
                horizontalLineTo(3f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(18f)
                close()
                moveTo(3f, 16f)
                verticalLineToRelative(1.75f)
                curveTo(3f, 19.55f, 4.46f, 21f, 6.25f, 21f)
                horizontalLineToRelative(11.5f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineTo(16f)
                horizontalLineTo(3f)
                close()
                moveToRelative(18f, -9.75f)
                verticalLineTo(8f)
                horizontalLineTo(3f)
                verticalLineTo(6.25f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                horizontalLineToRelative(11.5f)
                curveTo(19.55f, 3f, 21f, 4.46f, 21f, 6.25f)
                close()
            }
        }.build()
        return _LayoutRowThree24!!
    }

@Suppress("ObjectPropertyName")
private var _LayoutRowThree24: ImageVector? = null
