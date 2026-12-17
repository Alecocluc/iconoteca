package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.WindowsLogo: ImageVector
    get() {
        if (_WindowsLogo != null) {
            return _WindowsLogo!!
        }
        _WindowsLogo = ImageVector.Builder(
            name = "WindowsLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 138f)
                horizontalLineTo(136f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(57.45f)
                arcToRelative(6f, 6f, 0f, false, false, 4.93f, 5.91f)
                lineToRelative(80f, 14.54f)
                arcToRelative(5.46f, 5.46f, 0f, false, false, 1.07f, 0.1f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(144f)
                arcTo(6f, 6f, 0f, false, false, 216f, 138f)
                close()
                moveToRelative(-6f, 70.81f)
                lineToRelative(-68f, -12.36f)
                verticalLineTo(150f)
                horizontalLineToRelative(68f)
                close()
                moveTo(104f, 138f)
                horizontalLineTo(40f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(40f)
                arcToRelative(6f, 6f, 0f, false, false, 4.93f, 5.9f)
                lineToRelative(64f, 11.64f)
                arcToRelative(6.36f, 6.36f, 0f, false, false, 1.07f, 0.1f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(144f)
                arcTo(6f, 6f, 0f, false, false, 104f, 138f)
                close()
                moveToRelative(-6f, 50.45f)
                lineTo(46f, 179f)
                verticalLineTo(150f)
                horizontalLineTo(98f)
                close()
                moveTo(219.84f, 35.39f)
                arcToRelative(6f, 6f, 0f, false, false, -4.91f, -1.29f)
                lineToRelative(-80f, 14.54f)
                arcTo(6f, 6f, 0f, false, false, 130f, 54.55f)
                verticalLineTo(112f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 6f)
                horizontalLineToRelative(80f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(40f)
                arcTo(6f, 6f, 0f, false, false, 219.84f, 35.39f)
                close()
                moveTo(210f, 106f)
                horizontalLineTo(142f)
                verticalLineTo(59.55f)
                lineToRelative(68f, -12.36f)
                close()
                moveTo(107.84f, 55.76f)
                arcToRelative(6f, 6f, 0f, false, false, -4.91f, -1.3f)
                lineToRelative(-64f, 11.64f)
                arcTo(6f, 6f, 0f, false, false, 34f, 72f)
                verticalLineToRelative(40f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 6f)
                horizontalLineToRelative(64f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(60.36f)
                arcTo(6f, 6f, 0f, false, false, 107.84f, 55.76f)
                close()
                moveTo(98f, 106f)
                horizontalLineTo(46f)
                verticalLineTo(77f)
                lineToRelative(52f, -9.46f)
                close()
            }
        }.build()
        return _WindowsLogo!!
    }

@Suppress("ObjectPropertyName")
private var _WindowsLogo: ImageVector? = null
