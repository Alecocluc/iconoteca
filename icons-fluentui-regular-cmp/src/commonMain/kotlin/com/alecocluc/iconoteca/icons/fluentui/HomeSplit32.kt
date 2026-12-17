package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.HomeSplit32: ImageVector
    get() {
        if (_HomeSplit32 != null) {
            return _HomeSplit32!!
        }
        _HomeSplit32 = ImageVector.Builder(
            name = "HomeSplit32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.19f, 4.3f)
                curveToRelative(0.47f, -0.4f, 1.15f, -0.4f, 1.62f, 0f)
                lineToRelative(9.75f, 8.3f)
                curveToRelative(0.28f, 0.25f, 0.44f, 0.6f, 0.44f, 0.96f)
                verticalLineTo(26.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-21f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(13.56f)
                curveToRelative(0f, -0.37f, 0.16f, -0.71f, 0.44f, -0.95f)
                lineToRelative(9.75f, -8.31f)
                close()
                moveToRelative(2.92f, -1.52f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, -4.22f, 0f)
                lineToRelative(-9.75f, 8.3f)
                arcTo(3.25f, 3.25f, 0f, false, false, 3f, 13.57f)
                verticalLineTo(26.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5.5f, 29f)
                horizontalLineToRelative(21f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineTo(13.56f)
                curveToRelative(0f, -0.95f, -0.42f, -1.86f, -1.14f, -2.47f)
                lineTo(18.1f, 2.78f)
                close()
                moveTo(17f, 8f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineTo(8f)
                close()
                moveToRelative(-1f, 6f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineToRelative(-2f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
                moveToRelative(1f, 8f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineToRelative(-2f)
                close()
            }
        }.build()
        return _HomeSplit32!!
    }

@Suppress("ObjectPropertyName")
private var _HomeSplit32: ImageVector? = null
