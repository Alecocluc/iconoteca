package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Flashlight16: ImageVector
    get() {
        if (_Flashlight16 != null) {
            return _Flashlight16!!
        }
        _Flashlight16 = ImageVector.Builder(
            name = "Flashlight16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.5f, 1f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                verticalLineToRelative(-1f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveToRelative(2.65f, 0.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, 0.7f)
                lineToRelative(-1f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, -0.7f)
                lineToRelative(1f, -1f)
                close()
                moveToRelative(-7.71f, 0.7f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.12f, 0f)
                lineToRelative(5.59f, 5.59f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 2.12f)
                lineToRelative(-0.94f, 0.94f)
                lineTo(5.5f, 2.8f)
                lineToRelative(0.94f, -0.95f)
                close()
                moveTo(5f, 3.71f)
                verticalLineToRelative(3.58f)
                lineToRelative(-3.65f, 3.65f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 2.12f)
                lineToRelative(1.59f, 1.59f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.12f, 0f)
                lineTo(8.71f, 11f)
                horizontalLineToRelative(3.58f)
                lineTo(5f, 3.7f)
                close()
                moveToRelative(1.85f, 6.14f)
                lineToRelative(-1f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineToRelative(1f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, 0.7f)
                close()
                moveTo(14.5f, 5f)
                horizontalLineToRelative(-1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                close()
            }
        }.build()
        return _Flashlight16!!
    }

@Suppress("ObjectPropertyName")
private var _Flashlight16: ImageVector? = null
