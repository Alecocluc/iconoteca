package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ProhibitedNote20: ImageVector
    get() {
        if (_ProhibitedNote20 != null) {
            return _ProhibitedNote20!!
        }
        _ProhibitedNote20 = ImageVector.Builder(
            name = "ProhibitedNote20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 10f)
                verticalLineToRelative(0.17f)
                arcToRelative(3f, 3f, 0f, false, false, -1f, -0.17f)
                curveToRelative(0f, -1.75f, -0.64f, -3.36f, -1.7f, -4.58f)
                lineToRelative(-9.88f, 9.87f)
                arcTo(6.97f, 6.97f, 0f, false, false, 9f, 16.93f)
                verticalLineTo(17f)
                arcToRelative(3f, 3f, 0f, false, false, 0.16f, 0.96f)
                arcTo(8f, 8f, 0f, true, true, 18f, 10f)
                close()
                moveTo(4.7f, 14.58f)
                lineToRelative(9.88f, -9.87f)
                arcToRelative(7f, 7f, 0f, false, false, -9.87f, 9.87f)
                close()
                moveTo(12f, 11f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(5f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineToRelative(-4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineToRelative(-5f)
                close()
                moveToRelative(0.5f, 5f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                horizontalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, -1f)
                close()
                moveToRelative(-0.5f, -2.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                horizontalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
            }
        }.build()
        return _ProhibitedNote20!!
    }

@Suppress("ObjectPropertyName")
private var _ProhibitedNote20: ImageVector? = null
