package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.HeadphonesSoundWave24: ImageVector
    get() {
        if (_HeadphonesSoundWave24 != null) {
            return _HeadphonesSoundWave24!!
        }
        _HeadphonesSoundWave24 = ImageVector.Builder(
            name = "HeadphonesSoundWave24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.5f, 12f)
                arcToRelative(8.5f, 8.5f, 0f, false, true, 17f, 0f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-2.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(6.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineTo(19f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineToRelative(-7f)
                arcToRelative(10f, 10f, 0f, false, false, -20f, 0f)
                verticalLineToRelative(7f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(0.75f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-6.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineTo(3.5f)
                verticalLineToRelative(-2f)
                close()
                moveToRelative(17f, 3.5f)
                verticalLineTo(19f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(1.5f)
                close()
                moveTo(3.5f, 19f)
                verticalLineToRelative(-3.5f)
                horizontalLineTo(5f)
                verticalLineToRelative(5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3.5f, 19f)
                close()
                moveToRelative(9.25f, -7.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(10.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-10.5f)
                close()
                moveToRelative(-4f, 2.25f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-4.5f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveToRelative(7.25f, 0.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-4.5f)
                close()
            }
        }.build()
        return _HeadphonesSoundWave24!!
    }

@Suppress("ObjectPropertyName")
private var _HeadphonesSoundWave24: ImageVector? = null
