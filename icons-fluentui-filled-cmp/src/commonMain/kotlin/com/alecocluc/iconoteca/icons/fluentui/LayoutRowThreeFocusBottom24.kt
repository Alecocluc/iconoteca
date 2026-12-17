package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LayoutRowThreeFocusBottom24: ImageVector
    get() {
        if (_LayoutRowThreeFocusBottom24 != null) {
            return _LayoutRowThreeFocusBottom24!!
        }
        _LayoutRowThreeFocusBottom24 = ImageVector.Builder(
            name = "LayoutRowThreeFocusBottom24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.25f, 21f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 17.75f)
                verticalLineTo(6.25f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                horizontalLineToRelative(11.5f)
                curveTo(19.55f, 3f, 21f, 4.46f, 21f, 6.25f)
                verticalLineToRelative(11.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(6.25f)
                close()
                moveTo(19.5f, 10f)
                horizontalLineToRelative(-15f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(15f)
                verticalLineToRelative(-5f)
                close()
                moveToRelative(0f, -1.5f)
                verticalLineTo(6.25f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineTo(6.25f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineTo(8.5f)
                horizontalLineToRelative(15f)
                close()
            }
        }.build()
        return _LayoutRowThreeFocusBottom24!!
    }

@Suppress("ObjectPropertyName")
private var _LayoutRowThreeFocusBottom24: ImageVector? = null
