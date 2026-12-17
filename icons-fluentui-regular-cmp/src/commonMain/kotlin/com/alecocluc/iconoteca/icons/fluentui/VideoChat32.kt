package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VideoChat32: ImageVector
    get() {
        if (_VideoChat32 != null) {
            return _VideoChat32!!
        }
        _VideoChat32 = ImageVector.Builder(
            name = "VideoChat32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.5f, 6f)
                arcTo(4.5f, 4.5f, 0f, false, false, 2f, 10.5f)
                verticalLineToRelative(5.77f)
                arcToRelative(9.04f, 9.04f, 0f, false, true, 2f, -1.57f)
                verticalLineToRelative(-4.2f)
                arcTo(2.5f, 2.5f, 0f, false, true, 6.5f, 8f)
                horizontalLineToRelative(11f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.5f, 2.5f)
                verticalLineToRelative(11f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-0.12f)
                curveToRelative(-0.12f, 0.7f, -0.32f, 1.37f, -0.59f, 2f)
                horizontalLineToRelative(0.71f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.5f)
                verticalLineToRelative(-0.49f)
                lineToRelative(4.47f, 3.09f)
                arcTo(2.25f, 2.25f, 0f, false, false, 30f, 22.25f)
                verticalLineTo(9.75f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, -3.53f, -1.85f)
                lineTo(22f, 11f)
                verticalLineToRelative(-0.49f)
                arcTo(4.5f, 4.5f, 0f, false, false, 17.5f, 6f)
                horizontalLineToRelative(-11f)
                close()
                moveTo(22f, 13.42f)
                lineToRelative(5.6f, -3.87f)
                curveToRelative(0.17f, -0.12f, 0.4f, 0f, 0.4f, 0.2f)
                verticalLineToRelative(12.5f)
                curveToRelative(0f, 0.2f, -0.23f, 0.32f, -0.4f, 0.2f)
                lineTo(22f, 18.58f)
                verticalLineToRelative(-5.16f)
                close()
                moveTo(8.5f, 30f)
                arcToRelative(7.5f, 7.5f, 0f, true, false, -6.63f, -3.99f)
                lineToRelative(-0.85f, 3.37f)
                curveToRelative(-0.1f, 0.37f, 0.24f, 0.7f, 0.6f, 0.6f)
                lineTo(5f, 29.14f)
                curveToRelative(1.05f, 0.56f, 2.24f, 0.87f, 3.51f, 0.87f)
                close()
                moveTo(5f, 21.25f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
                moveTo(5.75f, 25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-3.5f)
                close()
            }
        }.build()
        return _VideoChat32!!
    }

@Suppress("ObjectPropertyName")
private var _VideoChat32: ImageVector? = null
