package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.HeadphonesSoundWave48: ImageVector
    get() {
        if (_HeadphonesSoundWave48 != null) {
            return _HeadphonesSoundWave48!!
        }
        _HeadphonesSoundWave48 = ImageVector.Builder(
            name = "HeadphonesSoundWave48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.5f, 24f)
                arcToRelative(17.5f, 17.5f, 0f, true, true, 35f, 0f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(-5.25f)
                curveToRelative(-0.69f, 0f, -1.25f, 0.56f, -1.25f, 1.25f)
                verticalLineToRelative(13.5f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(2f)
                arcTo(5.75f, 5.75f, 0f, false, false, 44f, 38.25f)
                verticalLineTo(24f)
                arcToRelative(20f, 20f, 0f, true, false, -40f, 0f)
                verticalLineToRelative(14.25f)
                arcTo(5.75f, 5.75f, 0f, false, false, 9.75f, 44f)
                horizontalLineToRelative(2f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineToRelative(-13.5f)
                curveToRelative(0f, -0.69f, -0.56f, -1.25f, -1.25f, -1.25f)
                horizontalLineTo(6.5f)
                verticalLineToRelative(-4f)
                close()
                moveToRelative(31f, 6.5f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(7.75f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineToRelative(-0.75f)
                verticalLineToRelative(-11f)
                close()
                moveToRelative(-31f, 0f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(11f)
                horizontalLineToRelative(-0.75f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3.25f, -3.25f)
                verticalLineTo(30.5f)
                close()
                moveToRelative(16.25f, -7.25f)
                verticalLineToRelative(21.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 2.5f, 0f)
                verticalLineToRelative(-21.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                close()
                moveTo(18.25f, 28f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(9.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                verticalLineToRelative(-9.5f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                close()
                moveTo(31f, 29.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                verticalLineToRelative(9.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 2.5f, 0f)
                verticalLineToRelative(-9.5f)
                close()
            }
        }.build()
        return _HeadphonesSoundWave48!!
    }

@Suppress("ObjectPropertyName")
private var _HeadphonesSoundWave48: ImageVector? = null
