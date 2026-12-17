package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DualScreenHeader24: ImageVector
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
                moveTo(22f, 8f)
                verticalLineToRelative(10.25f)
                curveToRelative(0f, 0.97f, -0.79f, 1.75f, -1.75f, 1.75f)
                horizontalLineTo(13f)
                curveToRelative(-0.09f, 0f, -0.17f, 0f, -0.26f, -0.02f)
                verticalLineTo(8f)
                horizontalLineTo(22f)
                close()
                moveTo(11.24f, 8f)
                verticalLineToRelative(11.98f)
                lineTo(11f, 20f)
                horizontalLineTo(3.75f)
                curveTo(2.78f, 20f, 2f, 19.2f, 2f, 18.25f)
                verticalLineTo(8f)
                horizontalLineToRelative(9.24f)
                close()
                moveTo(11f, 4f)
                curveToRelative(0.08f, 0f, 0.16f, 0f, 0.24f, 0.02f)
                verticalLineTo(7f)
                horizontalLineTo(2f)
                verticalLineTo(5.75f)
                curveTo(2f, 4.8f, 2.78f, 4f, 3.75f, 4f)
                horizontalLineTo(11f)
                close()
                moveToRelative(9.25f, 0f)
                curveTo(21.2f, 4f, 22f, 4.8f, 22f, 5.75f)
                verticalLineTo(7f)
                horizontalLineToRelative(-9.26f)
                verticalLineTo(4.02f)
                lineTo(13f, 4f)
                horizontalLineToRelative(7.25f)
                close()
            }
        }.build()
        return _DualScreenHeader24!!
    }

@Suppress("ObjectPropertyName")
private var _DualScreenHeader24: ImageVector? = null
