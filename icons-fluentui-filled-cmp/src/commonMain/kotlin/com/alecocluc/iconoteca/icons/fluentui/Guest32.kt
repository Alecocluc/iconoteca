package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Guest32: ImageVector
    get() {
        if (_Guest32 != null) {
            return _Guest32!!
        }
        _Guest32 = ImageVector.Builder(
            name = "Guest32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23.5f, 2f)
                arcTo(3.5f, 3.5f, 0f, false, true, 27f, 5.5f)
                verticalLineToRelative(21f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -3.5f, 3.5f)
                horizontalLineToRelative(-15f)
                arcTo(3.5f, 3.5f, 0f, false, true, 5f, 26.5f)
                verticalLineToRelative(-21f)
                arcTo(3.5f, 3.5f, 0f, false, true, 8.5f, 2f)
                horizontalLineToRelative(15f)
                close()
                moveTo(13f, 6f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-4f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                close()
                moveToRelative(-1f, 9f)
                arcToRelative(4f, 4f, 0f, true, false, 8f, 0f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                close()
                moveToRelative(0.1f, 5f)
                arcToRelative(2.6f, 2.6f, 0f, false, false, -2.6f, 2.6f)
                curveToRelative(0f, 1.55f, 0.84f, 2.7f, 2.07f, 3.41f)
                curveToRelative(1.19f, 0.7f, 2.76f, 0.99f, 4.43f, 0.99f)
                reflectiveCurveToRelative(3.24f, -0.3f, 4.43f, -0.99f)
                arcToRelative(3.86f, 3.86f, 0f, false, false, 2.07f, -3.42f)
                arcTo(2.6f, 2.6f, 0f, false, false, 19.9f, 20f)
                horizontalLineToRelative(-7.8f)
                close()
            }
        }.build()
        return _Guest32!!
    }

@Suppress("ObjectPropertyName")
private var _Guest32: ImageVector? = null
