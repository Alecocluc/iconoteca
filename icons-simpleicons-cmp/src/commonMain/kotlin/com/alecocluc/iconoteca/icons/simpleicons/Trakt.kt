package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Trakt: ImageVector
    get() {
        if (_Trakt != null) {
            return _Trakt!!
        }
        _Trakt = ImageVector.Builder(
            name = "Trakt",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(15.082f, 15.107f)
                lineToRelative(-0.73f, -0.73f)
                lineToRelative(9.578f, -9.583f)
                arcToRelative(4.499f, 4.499f, 0f, false, false, -0.115f, -0.575f)
                lineTo(13.662f, 14.382f)
                lineToRelative(1.08f, 1.08f)
                lineToRelative(-0.73f, 0.73f)
                lineToRelative(-1.81f, -1.81f)
                lineTo(23.422f, 3.144f)
                curveToRelative(-0.075f, -0.15f, -0.155f, -0.3f, -0.25f, -0.44f)
                lineTo(11.508f, 14.377f)
                lineToRelative(2.154f, 2.155f)
                lineToRelative(-0.73f, 0.73f)
                lineToRelative(-7.193f, -7.199f)
                lineToRelative(0.73f, -0.73f)
                lineToRelative(4.309f, 4.31f)
                lineTo(22.546f, 1.86f)
                arcTo(5.618f, 5.618f, 0f, false, false, 18.362f, 0f)
                horizontalLineTo(5.635f)
                arcTo(5.637f, 5.637f, 0f, false, false, 0f, 5.634f)
                verticalLineTo(18.37f)
                arcTo(5.632f, 5.632f, 0f, false, false, 5.635f, 24f)
                horizontalLineToRelative(12.732f)
                curveTo(21.477f, 24f, 24f, 21.48f, 24f, 18.37f)
                verticalLineTo(6.19f)
                lineToRelative(-8.913f, 8.918f)
                close()
                moveToRelative(-4.314f, -2.155f)
                lineTo(6.814f, 8.988f)
                lineToRelative(0.73f, -0.73f)
                lineToRelative(3.954f, 3.96f)
                close()
                moveToRelative(1.075f, -1.084f)
                lineToRelative(-3.954f, -3.96f)
                lineToRelative(0.73f, -0.73f)
                lineToRelative(3.959f, 3.96f)
                close()
                moveToRelative(9.853f, 5.688f)
                arcToRelative(4.141f, 4.141f, 0f, false, true, -4.14f, 4.14f)
                horizontalLineTo(6.438f)
                arcToRelative(4.144f, 4.144f, 0f, false, true, -4.139f, -4.14f)
                verticalLineTo(6.438f)
                arcTo(4.141f, 4.141f, 0f, false, true, 6.44f, 2.3f)
                horizontalLineToRelative(10.387f)
                verticalLineToRelative(1.04f)
                horizontalLineTo(6.438f)
                curveToRelative(-1.71f, 0f, -3.099f, 1.39f, -3.099f, 3.1f)
                verticalLineTo(17.55f)
                curveToRelative(0f, 1.71f, 1.39f, 3.105f, 3.1f, 3.105f)
                horizontalLineToRelative(11.117f)
                curveToRelative(1.71f, 0f, 3.1f, -1.395f, 3.1f, -3.105f)
                verticalLineToRelative(-1.754f)
                horizontalLineToRelative(1.04f)
                verticalLineToRelative(1.754f)
                close()
            }
        }.build()
        return _Trakt!!
    }

@Suppress("ObjectPropertyName")
private var _Trakt: ImageVector? = null
