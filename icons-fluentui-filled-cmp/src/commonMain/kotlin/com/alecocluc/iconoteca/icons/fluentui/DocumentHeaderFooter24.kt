package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentHeaderFooter24: ImageVector
    get() {
        if (_DocumentHeaderFooter24 != null) {
            return _DocumentHeaderFooter24!!
        }
        _DocumentHeaderFooter24 = ImageVector.Builder(
            name = "DocumentHeaderFooter24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.75f, 2f)
                curveToRelative(1.2f, 0f, 2.17f, 0.93f, 2.24f, 2.1f)
                lineToRelative(0.01f, 0.15f)
                verticalLineToRelative(15.5f)
                curveToRelative(0f, 1.2f, -0.93f, 2.17f, -2.1f, 2.24f)
                lineToRelative(-0.15f, 0.01f)
                horizontalLineTo(6.25f)
                curveToRelative(-1.2f, 0f, -2.17f, -0.93f, -2.24f, -2.1f)
                lineTo(4f, 19.75f)
                verticalLineTo(4.25f)
                curveToRelative(0f, -1.2f, 0.93f, -2.17f, 2.1f, -2.24f)
                lineTo(6.25f, 2f)
                horizontalLineToRelative(11.5f)
                close()
                moveTo(7.01f, 6.5f)
                curveTo(7f, 7.33f, 7.68f, 8f, 8.5f, 8f)
                horizontalLineToRelative(7f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                horizontalLineToRelative(-7f)
                curveTo(7.68f, 5f, 7f, 5.68f, 7f, 6.5f)
                close()
                moveToRelative(0f, 11f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(7f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                horizontalLineToRelative(-7f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.68f, -1.5f, 1.5f)
                close()
            }
        }.build()
        return _DocumentHeaderFooter24!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentHeaderFooter24: ImageVector? = null
