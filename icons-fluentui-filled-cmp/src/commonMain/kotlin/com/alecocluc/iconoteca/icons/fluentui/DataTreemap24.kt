package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DataTreemap24: ImageVector
    get() {
        if (_DataTreemap24 != null) {
            return _DataTreemap24!!
        }
        _DataTreemap24 = ImageVector.Builder(
            name = "DataTreemap24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 6.25f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                horizontalLineTo(9f)
                verticalLineToRelative(18f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 17.75f)
                verticalLineTo(6.25f)
                close()
                moveTo(10.5f, 21f)
                horizontalLineToRelative(7.25f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineTo(15.5f)
                horizontalLineTo(10.5f)
                verticalLineTo(21f)
                close()
                moveTo(21f, 14f)
                verticalLineTo(6.25f)
                curveTo(21f, 4.45f, 19.54f, 3f, 17.75f, 3f)
                horizontalLineTo(10.5f)
                verticalLineToRelative(11f)
                horizontalLineTo(21f)
                close()
            }
        }.build()
        return _DataTreemap24!!
    }

@Suppress("ObjectPropertyName")
private var _DataTreemap24: ImageVector? = null
