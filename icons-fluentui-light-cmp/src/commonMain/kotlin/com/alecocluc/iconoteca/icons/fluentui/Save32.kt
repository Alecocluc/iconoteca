package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.Save32: ImageVector
    get() {
        if (_Save32 != null) {
            return _Save32!!
        }
        _Save32 = ImageVector.Builder(
            name = "Save32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.5f, 29f)
                arcTo(4.5f, 4.5f, 0f, false, true, 3f, 24.5f)
                verticalLineToRelative(-17f)
                arcTo(4.5f, 4.5f, 0f, false, true, 7.5f, 3f)
                horizontalLineToRelative(13.84f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 3.19f, 1.32f)
                lineToRelative(3.15f, 3.15f)
                arcTo(4.5f, 4.5f, 0f, false, true, 29f, 10.66f)
                verticalLineTo(24.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-17f)
                close()
                moveToRelative(0f, -25f)
                arcTo(3.5f, 3.5f, 0f, false, false, 4f, 7.5f)
                verticalLineToRelative(17f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3f, 3.46f)
                verticalLineTo(18.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 9.5f, 16f)
                horizontalLineToRelative(13f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.5f, 2.5f)
                verticalLineToRelative(9.46f)
                curveToRelative(1.7f, -0.24f, 3f, -1.7f, 3f, -3.46f)
                verticalLineTo(10.66f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -1.03f, -2.48f)
                lineToRelative(-3.15f, -3.15f)
                arcTo(3.5f, 3.5f, 0f, false, false, 22f, 4.06f)
                verticalLineTo(9.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-8f)
                arcTo(2.5f, 2.5f, 0f, false, true, 9f, 9.5f)
                verticalLineTo(4f)
                horizontalLineTo(7.5f)
                close()
                moveTo(24f, 28f)
                verticalLineToRelative(-9.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-13f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineTo(28f)
                horizontalLineToRelative(16f)
                close()
                moveTo(21f, 4f)
                horizontalLineTo(10f)
                verticalLineToRelative(5.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(8f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(4f)
                close()
            }
        }.build()
        return _Save32!!
    }

@Suppress("ObjectPropertyName")
private var _Save32: ImageVector? = null
