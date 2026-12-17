package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Important20: ImageVector
    get() {
        if (_Important20 != null) {
            return _Important20!!
        }
        _Important20 = ImageVector.Builder(
            name = "Important20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 2f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                curveToRelative(0f, 2.23f, 0.79f, 5.2f, 1.22f, 6.69f)
                curveToRelative(0.24f, 0.79f, 0.97f, 1.31f, 1.78f, 1.31f)
                reflectiveCurveToRelative(1.54f, -0.52f, 1.78f, -1.31f)
                curveTo(12.2f, 10.2f, 13f, 7.25f, 13f, 5f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                close()
                moveToRelative(0f, 12f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -4f)
                close()
            }
        }.build()
        return _Important20!!
    }

@Suppress("ObjectPropertyName")
private var _Important20: ImageVector? = null
