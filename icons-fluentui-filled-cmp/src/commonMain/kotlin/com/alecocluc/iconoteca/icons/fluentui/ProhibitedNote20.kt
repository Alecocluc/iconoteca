package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ProhibitedNote20: ImageVector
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
                moveTo(18f, 10.17f)
                arcTo(8.02f, 8.02f, 0f, false, false, 10f, 2f)
                arcToRelative(8f, 8f, 0f, false, false, -0.84f, 15.96f)
                arcTo(3f, 3f, 0f, false, true, 9f, 17f)
                verticalLineToRelative(-0.58f)
                arcToRelative(6.47f, 6.47f, 0f, false, true, -3.04f, -1.32f)
                lineToRelative(1.57f, -1.57f)
                lineToRelative(7.57f, -7.57f)
                arcTo(6.47f, 6.47f, 0f, false, true, 16.5f, 10f)
                horizontalLineToRelative(0.5f)
                arcToRelative(3f, 3f, 0f, false, true, 1f, 0.17f)
                close()
                moveTo(14.04f, 4.9f)
                lineTo(4.9f, 14.04f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, 9.13f, -9.13f)
                close()
                moveTo(10f, 13f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(5f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineToRelative(-5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineToRelative(-4f)
                close()
                moveToRelative(6.5f, 3f)
                horizontalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, 1f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                close()
                moveToRelative(-4f, -3f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, 1f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                horizontalLineToRelative(-4f)
                close()
            }
        }.build()
        return _ProhibitedNote20!!
    }

@Suppress("ObjectPropertyName")
private var _ProhibitedNote20: ImageVector? = null
