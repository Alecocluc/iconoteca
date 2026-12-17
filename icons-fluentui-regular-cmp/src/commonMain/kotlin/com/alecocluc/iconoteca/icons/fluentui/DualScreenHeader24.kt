package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DualScreenHeader24: ImageVector
    get() {
        if (_DualScreenHeader24 != null) {
            return _DualScreenHeader24!!
        }
        _DualScreenHeader24 = ImageVector.Builder(
            name = "DualScreenHeader24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.75f, 4f)
                horizontalLineToRelative(7.5f)
                curveTo(21.2f, 4f, 22f, 4.8f, 22f, 5.75f)
                verticalLineToRelative(12.5f)
                curveToRelative(0f, 0.97f, -0.79f, 1.75f, -1.75f, 1.75f)
                horizontalLineTo(3.75f)
                curveTo(2.78f, 20f, 2f, 19.2f, 2f, 18.25f)
                verticalLineTo(5.75f)
                curveTo(2f, 4.8f, 2.78f, 4f, 3.75f, 4f)
                horizontalLineToRelative(9f)
                close()
                moveToRelative(7.75f, 3f)
                horizontalLineToRelative(-7.75f)
                verticalLineToRelative(11.5f)
                horizontalLineToRelative(7.5f)
                curveToRelative(0.13f, 0f, 0.25f, -0.11f, 0.25f, -0.25f)
                verticalLineTo(7f)
                close()
                moveToRelative(-9.25f, 0f)
                horizontalLineTo(3.5f)
                verticalLineToRelative(11.25f)
                curveToRelative(0f, 0.14f, 0.11f, 0.25f, 0.25f, 0.25f)
                horizontalLineToRelative(7.5f)
                verticalLineTo(7f)
                close()
            }
        }.build()
        return _DualScreenHeader24!!
    }

@Suppress("ObjectPropertyName")
private var _DualScreenHeader24: ImageVector? = null
