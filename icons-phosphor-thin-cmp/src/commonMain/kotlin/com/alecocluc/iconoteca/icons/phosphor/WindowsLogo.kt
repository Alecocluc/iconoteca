package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.WindowsLogo: ImageVector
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
                moveTo(216f, 140f)
                horizontalLineTo(136f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(57.45f)
                arcToRelative(4f, 4f, 0f, false, false, 3.28f, 3.94f)
                lineToRelative(80f, 14.55f)
                arcToRelative(4.37f, 4.37f, 0f, false, false, 0.72f, 0.06f)
                arcToRelative(4f, 4f, 0f, false, false, 2.56f, -0.93f)
                arcTo(4f, 4f, 0f, false, false, 220f, 216f)
                verticalLineTo(144f)
                arcTo(4f, 4f, 0f, false, false, 216f, 140f)
                close()
                moveToRelative(-4f, 71.21f)
                lineToRelative(-72f, -13.09f)
                verticalLineTo(148f)
                horizontalLineToRelative(72f)
                close()
                moveTo(104f, 140f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(40f)
                arcToRelative(4f, 4f, 0f, false, false, 3.28f, 3.94f)
                lineToRelative(64f, 11.63f)
                arcToRelative(3.51f, 3.51f, 0f, false, false, 0.72f, 0.07f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(144f)
                arcTo(4f, 4f, 0f, false, false, 104f, 140f)
                close()
                moveToRelative(-4f, 50.84f)
                lineTo(44f, 180.66f)
                verticalLineTo(148f)
                horizontalLineToRelative(56f)
                close()
                moveTo(218.56f, 36.93f)
                arcToRelative(4f, 4f, 0f, false, false, -3.28f, -0.87f)
                lineToRelative(-80f, 14.55f)
                arcTo(4f, 4f, 0f, false, false, 132f, 54.55f)
                verticalLineTo(112f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineToRelative(80f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(40f)
                arcTo(4f, 4f, 0f, false, false, 218.56f, 36.93f)
                close()
                moveTo(212f, 108f)
                horizontalLineTo(140f)
                verticalLineTo(57.88f)
                lineToRelative(72f, -13.09f)
                close()
                moveTo(103.28f, 56.43f)
                lineToRelative(-64f, 11.63f)
                arcTo(4f, 4f, 0f, false, false, 36f, 72f)
                verticalLineToRelative(40f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineToRelative(64f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(60.36f)
                arcToRelative(4f, 4f, 0f, false, false, -4.72f, -3.93f)
                close()
                moveTo(100f, 108f)
                horizontalLineTo(44f)
                verticalLineTo(75.34f)
                lineToRelative(56f, -10.18f)
                close()
            }
        }.build()
        return _WindowsLogo!!
    }

@Suppress("ObjectPropertyName")
private var _WindowsLogo: ImageVector? = null
