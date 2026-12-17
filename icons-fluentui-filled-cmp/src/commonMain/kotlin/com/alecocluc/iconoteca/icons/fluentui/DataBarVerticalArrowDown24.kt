package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DataBarVerticalArrowDown24: ImageVector
    get() {
        if (_DataBarVerticalArrowDown24 != null) {
            return _DataBarVerticalArrowDown24!!
        }
        _DataBarVerticalArrowDown24 = ImageVector.Builder(
            name = "DataBarVerticalArrowDown24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.25f, 3f)
                curveTo(17.01f, 3f, 16f, 4f, 16f, 5.25f)
                verticalLineToRelative(5.92f)
                arcToRelative(6.51f, 6.51f, 0f, false, true, 4.5f, 0.56f)
                verticalLineTo(5.25f)
                curveTo(20.5f, 4f, 19.5f, 3f, 18.25f, 3f)
                close()
                moveTo(14f, 9.25f)
                verticalLineToRelative(2.77f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, -1.99f, 8.96f)
                lineToRelative(-0.26f, 0.02f)
                curveToRelative(-1.24f, 0f, -2.25f, -1f, -2.25f, -2.25f)
                verticalLineToRelative(-9.5f)
                arcToRelative(2.25f, 2.25f, 0f, true, true, 4.5f, 0f)
                close()
                moveTo(5.25f, 11f)
                curveTo(4.01f, 11f, 3f, 12f, 3f, 13.25f)
                verticalLineToRelative(5.5f)
                arcToRelative(2.25f, 2.25f, 0f, true, false, 4.5f, 0f)
                verticalLineToRelative(-5.5f)
                curveTo(7.5f, 12f, 6.5f, 11f, 5.25f, 11f)
                close()
                moveTo(23f, 17.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 11f, 0f)
                close()
                moveToRelative(-5f, -3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(4.8f)
                lineToRelative(-1.65f, -1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(2.5f, 2.5f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(2.5f, -2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineTo(18f, 19.29f)
                verticalLineTo(14.5f)
                close()
            }
        }.build()
        return _DataBarVerticalArrowDown24!!
    }

@Suppress("ObjectPropertyName")
private var _DataBarVerticalArrowDown24: ImageVector? = null
