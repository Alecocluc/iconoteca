package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ScanQrCode24: ImageVector
    get() {
        if (_ScanQrCode24 != null) {
            return _ScanQrCode24!!
        }
        _ScanQrCode24 = ImageVector.Builder(
            name = "ScanQrCode24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.25f, 4f)
                curveTo(4.56f, 4f, 4f, 4.56f, 4f, 5.25f)
                verticalLineTo(8f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0f)
                verticalLineTo(5.25f)
                curveTo(2f, 3.45f, 3.46f, 2f, 5.25f, 2f)
                horizontalLineTo(8f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 2f)
                horizontalLineTo(5.25f)
                close()
                moveToRelative(0f, 16f)
                curveTo(4.56f, 20f, 4f, 19.44f, 4f, 18.75f)
                verticalLineTo(16f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(2.75f)
                curveTo(2f, 20.55f, 3.46f, 22f, 5.25f, 22f)
                horizontalLineTo(8f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(5.25f)
                close()
                moveTo(20f, 5.25f)
                curveTo(20f, 4.56f, 19.44f, 4f, 18.75f, 4f)
                horizontalLineTo(16f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(2.75f)
                curveTo(20.55f, 2f, 22f, 3.46f, 22f, 5.25f)
                verticalLineTo(8f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineTo(5.25f)
                close()
                moveTo(18.75f, 20f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineTo(16f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(2.75f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(16f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(2.75f)
                close()
                moveTo(7f, 7f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(3f)
                horizontalLineTo(7f)
                verticalLineTo(7f)
                close()
                moveToRelative(7f, 3f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(4f)
                horizontalLineTo(7f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(-4f)
                close()
                moveToRelative(0f, 0f)
                verticalLineTo(7f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(-3f)
                close()
            }
        }.build()
        return _ScanQrCode24!!
    }

@Suppress("ObjectPropertyName")
private var _ScanQrCode24: ImageVector? = null
