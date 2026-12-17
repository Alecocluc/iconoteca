package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Save32: ImageVector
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
                moveTo(11.5f, 12f)
                arcTo(2.5f, 2.5f, 0f, false, true, 9f, 9.5f)
                verticalLineTo(3f)
                horizontalLineTo(7.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 3f, 7.5f)
                verticalLineToRelative(17f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4f, 4.47f)
                verticalLineTo(18.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 9.5f, 16f)
                horizontalLineToRelative(13f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.5f, 2.5f)
                verticalLineToRelative(10.47f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4f, -4.47f)
                verticalLineTo(10.45f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -1.32f, -3.18f)
                lineToRelative(-2.95f, -2.95f)
                arcTo(4.5f, 4.5f, 0f, false, false, 22f, 3.02f)
                verticalLineTo(9.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-8f)
                close()
                moveTo(20f, 3f)
                horizontalLineToRelative(-9f)
                verticalLineToRelative(6.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineTo(3f)
                close()
                moveToRelative(3f, 26f)
                horizontalLineTo(9f)
                verticalLineTo(18.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(13f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(29f)
                close()
            }
        }.build()
        return _Save32!!
    }

@Suppress("ObjectPropertyName")
private var _Save32: ImageVector? = null
