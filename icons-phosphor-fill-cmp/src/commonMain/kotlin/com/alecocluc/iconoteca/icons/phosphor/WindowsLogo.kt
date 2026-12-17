package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.WindowsLogo: ImageVector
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
                moveTo(112f, 144f)
                verticalLineToRelative(51.64f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                arcToRelative(8.54f, 8.54f, 0f, false, true, -1.43f, -0.13f)
                lineToRelative(-64f, -11.64f)
                arcTo(8f, 8f, 0f, false, true, 32f, 184f)
                verticalLineTo(144f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(64f)
                arcTo(8f, 8f, 0f, false, true, 112f, 144f)
                close()
                moveToRelative(-2.87f, -89.78f)
                arcToRelative(8f, 8f, 0f, false, false, -6.56f, -1.73f)
                lineToRelative(-64f, 11.64f)
                arcTo(8f, 8f, 0f, false, false, 32f, 72f)
                verticalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(60.36f)
                arcTo(8f, 8f, 0f, false, false, 109.13f, 54.22f)
                close()
                moveTo(216f, 136f)
                horizontalLineTo(136f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(57.45f)
                arcToRelative(8f, 8f, 0f, false, false, 6.57f, 7.88f)
                lineToRelative(80f, 14.54f)
                arcTo(7.61f, 7.61f, 0f, false, false, 216f, 224f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(144f)
                arcTo(8f, 8f, 0f, false, false, 216f, 136f)
                close()
                moveToRelative(5.13f, -102.14f)
                arcToRelative(8f, 8f, 0f, false, false, -6.56f, -1.73f)
                lineToRelative(-80f, 14.55f)
                arcTo(8f, 8f, 0f, false, false, 128f, 54.55f)
                verticalLineTo(112f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineToRelative(80f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(40f)
                arcTo(8f, 8f, 0f, false, false, 221.13f, 33.86f)
                close()
            }
        }.build()
        return _WindowsLogo!!
    }

@Suppress("ObjectPropertyName")
private var _WindowsLogo: ImageVector? = null
