package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CallPark32: ImageVector
    get() {
        if (_CallPark32 != null) {
            return _CallPark32!!
        }
        _CallPark32 = ImageVector.Builder(
            name = "CallPark32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(13.66f, 12.08f)
                lineToRelative(-2.15f, 1.97f)
                arcToRelative(12.99f, 12.99f, 0f, false, false, 1.18f, 2.84f)
                arcToRelative(12.54f, 12.54f, 0f, false, false, 1.88f, 2.44f)
                lineToRelative(2.77f, -0.87f)
                arcToRelative(4f, 4f, 0f, false, true, 4.3f, 1.27f)
                lineToRelative(1.67f, 2.04f)
                arcToRelative(3.8f, 3.8f, 0f, false, true, -0.34f, 5.2f)
                curveToRelative(-2.64f, 2.46f, -6.74f, 3.1f, -9.6f, 0.5f)
                arcToRelative(31.8f, 31.8f, 0f, false, true, -9.55f, -16.48f)
                curveTo(3f, 7.19f, 5.64f, 4f, 9.07f, 2.96f)
                curveToRelative(1.94f, -0.6f, 4f, 0.42f, 4.71f, 2.32f)
                lineToRelative(0.92f, 2.45f)
                arcToRelative(4f, 4f, 0f, false, true, -1.04f, 4.35f)
                close()
                moveTo(20f, 3f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(11f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(3f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineToRelative(-4f)
                close()
                moveToRelative(4f, 6f)
                horizontalLineToRelative(-3f)
                verticalLineTo(5f)
                horizontalLineToRelative(3f)
                arcToRelative(2f, 2f, 0f, true, true, 0f, 4f)
                close()
            }
        }.build()
        return _CallPark32!!
    }

@Suppress("ObjectPropertyName")
private var _CallPark32: ImageVector? = null
