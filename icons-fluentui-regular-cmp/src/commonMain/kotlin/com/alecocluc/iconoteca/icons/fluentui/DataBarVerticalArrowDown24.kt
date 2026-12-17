package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DataBarVerticalArrowDown24: ImageVector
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
                curveToRelative(0.48f, -0.11f, 0.98f, -0.17f, 1.5f, -0.17f)
                verticalLineTo(5.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.5f, 0f)
                verticalLineToRelative(5.92f)
                curveToRelative(0.53f, 0.13f, 1.03f, 0.32f, 1.5f, 0.56f)
                verticalLineTo(5.25f)
                curveTo(20.5f, 4f, 19.5f, 3f, 18.25f, 3f)
                close()
                moveTo(14f, 9.25f)
                verticalLineToRelative(2.77f)
                curveToRelative(-0.57f, 0.36f, -1.07f, 0.81f, -1.5f, 1.33f)
                verticalLineToRelative(-4.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(8.09f)
                arcToRelative(6.62f, 6.62f, 0f, false, false, 0f, 0.32f)
                verticalLineToRelative(1.1f)
                curveToRelative(0f, 0.21f, 0.1f, 0.42f, 0.26f, 0.55f)
                curveToRelative(0.17f, 0.6f, 0.43f, 1.16f, 0.75f, 1.68f)
                lineToRelative(-0.26f, 0.01f)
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
                moveToRelative(0f, 1.5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-5.5f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveToRelative(17.75f, 5f)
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
