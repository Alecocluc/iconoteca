package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DualScreenGroup24: ImageVector
    get() {
        if (_DualScreenGroup24 != null) {
            return _DualScreenGroup24!!
        }
        _DualScreenGroup24 = ImageVector.Builder(
            name = "DualScreenGroup24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.25f, 4f)
                curveTo(21.22f, 4f, 22f, 4.8f, 22f, 5.75f)
                verticalLineToRelative(12.5f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineToRelative(-7.24f)
                curveToRelative(-0.1f, 0f, -0.18f, 0f, -0.26f, -0.02f)
                verticalLineTo(4.02f)
                lineToRelative(0.26f, -0.02f)
                horizontalLineToRelative(7.24f)
                close()
                moveToRelative(-9.24f, 0f)
                curveToRelative(0.08f, 0f, 0.16f, 0f, 0.24f, 0.02f)
                verticalLineToRelative(15.96f)
                lineToRelative(-0.24f, 0.02f)
                horizontalLineTo(3.76f)
                curveTo(2.79f, 20f, 2f, 19.2f, 2f, 18.25f)
                verticalLineTo(5.75f)
                curveTo(2f, 4.8f, 2.79f, 4f, 3.76f, 4f)
                horizontalLineTo(11f)
                close()
            }
        }.build()
        return _DualScreenGroup24!!
    }

@Suppress("ObjectPropertyName")
private var _DualScreenGroup24: ImageVector? = null
