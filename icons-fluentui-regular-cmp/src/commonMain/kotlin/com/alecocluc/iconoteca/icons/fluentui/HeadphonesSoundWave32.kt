package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.HeadphonesSoundWave32: ImageVector
    get() {
        if (_HeadphonesSoundWave32 != null) {
            return _HeadphonesSoundWave32!!
        }
        _HeadphonesSoundWave32 = ImageVector.Builder(
            name = "HeadphonesSoundWave32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 15.5f)
                arcToRelative(11.5f, 11.5f, 0f, false, true, 23f, 0f)
                verticalLineTo(18f)
                horizontalLineToRelative(-4f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(10f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(1.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.5f)
                verticalLineToRelative(-10f)
                arcToRelative(13.5f, 13.5f, 0f, false, false, -27f, 0f)
                verticalLineToRelative(10f)
                arcTo(4.5f, 4.5f, 0f, false, false, 6.5f, 30f)
                horizontalLineTo(8f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(19f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(4f)
                verticalLineToRelative(-2.5f)
                close()
                moveTo(24f, 20f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(5.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineTo(24f)
                verticalLineToRelative(-8f)
                close()
                moveTo(4f, 20f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(-0.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4f, 25.5f)
                verticalLineTo(20f)
                close()
                moveToRelative(12.5f, -3f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(13f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineTo(17f)
                close()
                moveTo(12f, 20f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineToRelative(-5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
                moveToRelative(8f, 1f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineToRelative(-5f)
                close()
            }
        }.build()
        return _HeadphonesSoundWave32!!
    }

@Suppress("ObjectPropertyName")
private var _HeadphonesSoundWave32: ImageVector? = null
