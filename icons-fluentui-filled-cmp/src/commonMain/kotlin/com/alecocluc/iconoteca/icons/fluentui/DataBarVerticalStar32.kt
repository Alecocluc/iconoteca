package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DataBarVerticalStar32: ImageVector
    get() {
        if (_DataBarVerticalStar32 != null) {
            return _DataBarVerticalStar32!!
        }
        _DataBarVerticalStar32 = ImageVector.Builder(
            name = "DataBarVerticalStar32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23f, 15.5f)
                arcToRelative(7.5f, 7.5f, 0f, true, true, 0f, 15f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 0f, -15f)
                close()
                moveTo(6.5f, 15f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 3.5f, 3.5f)
                verticalLineToRelative(7f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, -7f, 0f)
                verticalLineToRelative(-7f)
                arcTo(3.5f, 3.5f, 0f, false, true, 6.5f, 15f)
                close()
                moveToRelative(9f, -6f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 3.5f, 3.5f)
                verticalLineToRelative(2.44f)
                arcToRelative(9f, 9f, 0f, false, false, -2.77f, 13.98f)
                arcTo(3.5f, 3.5f, 0f, false, true, 12f, 25.5f)
                verticalLineToRelative(-13f)
                arcTo(3.5f, 3.5f, 0f, false, true, 15.5f, 9f)
                close()
                moveToRelative(8.21f, 9.14f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.42f, 0f)
                lineToRelative(-0.94f, 2.83f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.43f, 1.36f)
                lineToRelative(2.4f, 1.7f)
                lineToRelative(-0.92f, 2.8f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.14f, 0.84f)
                lineTo(23f, 25.93f)
                lineToRelative(2.46f, 1.74f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.14f, -0.84f)
                lineToRelative(-0.93f, -2.8f)
                lineToRelative(2.41f, -1.7f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.43f, -1.36f)
                horizontalLineToRelative(-3f)
                lineToRelative(-0.94f, -2.83f)
                close()
                moveTo(24.5f, 3f)
                arcTo(3.5f, 3.5f, 0f, false, true, 28f, 6.5f)
                verticalLineToRelative(9.02f)
                arcToRelative(8.96f, 8.96f, 0f, false, false, -7f, -1.3f)
                verticalLineTo(6.5f)
                arcTo(3.5f, 3.5f, 0f, false, true, 24.5f, 3f)
                close()
            }
        }.build()
        return _DataBarVerticalStar32!!
    }

@Suppress("ObjectPropertyName")
private var _DataBarVerticalStar32: ImageVector? = null
