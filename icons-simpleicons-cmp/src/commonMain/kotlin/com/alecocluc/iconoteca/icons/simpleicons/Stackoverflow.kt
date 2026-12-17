package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Stackoverflow: ImageVector
    get() {
        if (_Stackoverflow != null) {
            return _Stackoverflow!!
        }
        _Stackoverflow = ImageVector.Builder(
            name = "Stackoverflow",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.725f, 0f)
                lineToRelative(-1.72f, 1.277f)
                lineToRelative(6.39f, 8.588f)
                lineToRelative(1.716f, -1.277f)
                lineTo(15.725f, 0f)
                close()
                moveToRelative(-3.94f, 3.418f)
                lineToRelative(-1.369f, 1.644f)
                lineToRelative(8.225f, 6.85f)
                lineToRelative(1.369f, -1.644f)
                lineToRelative(-8.225f, -6.85f)
                close()
                moveToRelative(-3.15f, 4.465f)
                lineToRelative(-0.905f, 1.94f)
                lineToRelative(9.702f, 4.517f)
                lineToRelative(0.904f, -1.94f)
                lineToRelative(-9.701f, -4.517f)
                close()
                moveToRelative(-1.85f, 4.86f)
                lineToRelative(-0.44f, 2.093f)
                lineToRelative(10.473f, 2.201f)
                lineToRelative(0.44f, -2.092f)
                lineToRelative(-10.473f, -2.203f)
                close()
                moveTo(1.89f, 15.47f)
                verticalLineTo(24f)
                horizontalLineToRelative(19.19f)
                verticalLineToRelative(-8.53f)
                horizontalLineToRelative(-2.133f)
                verticalLineToRelative(6.397f)
                horizontalLineTo(4.021f)
                verticalLineToRelative(-6.396f)
                horizontalLineTo(1.89f)
                close()
                moveToRelative(4.265f, 2.133f)
                verticalLineToRelative(2.13f)
                horizontalLineToRelative(10.66f)
                verticalLineToRelative(-2.13f)
                horizontalLineTo(6.154f)
                close()
            }
        }.build()
        return _Stackoverflow!!
    }

@Suppress("ObjectPropertyName")
private var _Stackoverflow: ImageVector? = null
