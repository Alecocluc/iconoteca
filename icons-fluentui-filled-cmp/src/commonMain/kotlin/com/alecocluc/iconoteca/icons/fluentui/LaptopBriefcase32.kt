package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LaptopBriefcase32: ImageVector
    get() {
        if (_LaptopBriefcase32 != null) {
            return _LaptopBriefcase32!!
        }
        _LaptopBriefcase32 = ImageVector.Builder(
            name = "LaptopBriefcase32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 9.25f)
                curveTo(4f, 7.45f, 5.46f, 6f, 7.25f, 6f)
                horizontalLineToRelative(17.5f)
                curveTo(26.55f, 6f, 28f, 7.46f, 28f, 9.25f)
                verticalLineToRelative(4.3f)
                arcToRelative(3.49f, 3.49f, 0f, false, false, -2.5f, -1.05f)
                horizontalLineToRelative(-4f)
                arcTo(3.5f, 3.5f, 0f, false, false, 18f, 16f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.5f, 3.5f)
                verticalLineTo(22f)
                horizontalLineTo(7.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 4f, 18.75f)
                verticalLineToRelative(-9.5f)
                close()
                moveTo(3f, 26f)
                horizontalLineToRelative(11.5f)
                verticalLineToRelative(-2f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                close()
                moveToRelative(16.5f, -10f)
                verticalLineToRelative(1.5f)
                horizontalLineToRelative(-1.25f)
                curveToRelative(-1.16f, 0f, -2.11f, 0.88f, -2.24f, 2f)
                horizontalLineTo(16f)
                verticalLineToRelative(7.25f)
                curveToRelative(0f, 1.24f, 1f, 2.25f, 2.25f, 2.25f)
                horizontalLineToRelative(10.5f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineTo(19.5f)
                horizontalLineToRelative(-0.01f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, -2.24f, -2f)
                horizontalLineTo(27.5f)
                verticalLineTo(16f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineToRelative(-4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                close()
                moveToRelative(2f, -0.5f)
                horizontalLineToRelative(4f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(1.5f)
                horizontalLineToRelative(-5f)
                verticalLineTo(16f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
            }
        }.build()
        return _LaptopBriefcase32!!
    }

@Suppress("ObjectPropertyName")
private var _LaptopBriefcase32: ImageVector? = null
