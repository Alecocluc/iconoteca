package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.WindowsLogo: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(136f, 144f)
                horizontalLineToRelative(80f)
                verticalLineToRelative(72f)
                lineToRelative(-80f, -14.55f)
                close()
                moveTo(40f, 184f)
                lineToRelative(64f, 11.64f)
                verticalLineTo(144f)
                horizontalLineTo(40f)
                close()
                moveTo(136f, 54.55f)
                verticalLineTo(112f)
                horizontalLineToRelative(80f)
                verticalLineTo(40f)
                close()
                moveTo(40f, 112f)
                horizontalLineToRelative(64f)
                verticalLineTo(60.36f)
                lineTo(40f, 72f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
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
                moveToRelative(-8f, 70.41f)
                lineToRelative(-64f, -11.63f)
                verticalLineTo(152f)
                horizontalLineToRelative(64f)
                close()
                moveTo(104f, 136f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, false, 6.57f, 7.87f)
                lineToRelative(64f, 11.64f)
                arcToRelative(8.54f, 8.54f, 0f, false, false, 1.43f, 0.13f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(144f)
                arcTo(8f, 8f, 0f, false, false, 104f, 136f)
                close()
                moveToRelative(-8f, 50.05f)
                lineToRelative(-48f, -8.73f)
                verticalLineTo(152f)
                horizontalLineTo(96f)
                close()
                moveTo(221.13f, 33.86f)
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
                moveTo(208f, 104f)
                horizontalLineTo(144f)
                verticalLineTo(61.22f)
                lineToRelative(64f, -11.63f)
                close()
                moveTo(109.13f, 54.22f)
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
                moveTo(96f, 104f)
                horizontalLineTo(48f)
                verticalLineTo(78.68f)
                lineTo(96f, 70f)
                close()
            }
        }.build()
        return _WindowsLogo!!
    }

@Suppress("ObjectPropertyName")
private var _WindowsLogo: ImageVector? = null
