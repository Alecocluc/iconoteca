package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.QrCode24: ImageVector
    get() {
        if (_QrCode24 != null) {
            return _QrCode24!!
        }
        _QrCode24 = ImageVector.Builder(
            name = "QrCode24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 6f)
                horizontalLineTo(6f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2f)
                verticalLineTo(6f)
                close()
                moveToRelative(-5f, -0.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5.5f, 3f)
                horizontalLineToRelative(3f)
                arcTo(2.5f, 2.5f, 0f, false, true, 11f, 5.5f)
                verticalLineToRelative(3f)
                arcTo(2.5f, 2.5f, 0f, false, true, 8.5f, 11f)
                horizontalLineToRelative(-3f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3f, 8.5f)
                verticalLineToRelative(-3f)
                close()
                moveTo(5.5f, 5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-3f)
                close()
                moveTo(6f, 16f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                horizontalLineTo(6f)
                verticalLineToRelative(-2f)
                close()
                moveToRelative(-3f, -0.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5.5f, 13f)
                horizontalLineToRelative(3f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.5f, 2.5f)
                verticalLineToRelative(3f)
                arcTo(2.5f, 2.5f, 0f, false, true, 8.5f, 21f)
                horizontalLineToRelative(-3f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3f, 18.5f)
                verticalLineToRelative(-3f)
                close()
                moveToRelative(2.5f, -0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-3f)
                close()
                moveTo(18f, 6f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2f)
                verticalLineTo(6f)
                close()
                moveToRelative(-2.5f, -3f)
                arcTo(2.5f, 2.5f, 0f, false, false, 13f, 5.5f)
                verticalLineToRelative(3f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, 2.5f)
                horizontalLineToRelative(3f)
                arcTo(2.5f, 2.5f, 0f, false, false, 21f, 8.5f)
                verticalLineToRelative(-3f)
                arcTo(2.5f, 2.5f, 0f, false, false, 18.5f, 3f)
                horizontalLineToRelative(-3f)
                close()
                moveTo(15f, 5.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(3f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-3f)
                close()
                moveTo(13f, 13f)
                horizontalLineToRelative(2.75f)
                verticalLineToRelative(2.75f)
                horizontalLineTo(13f)
                verticalLineTo(13f)
                close()
                moveToRelative(5.25f, 2.75f)
                horizontalLineToRelative(-2.5f)
                verticalLineToRelative(2.5f)
                horizontalLineTo(13f)
                verticalLineTo(21f)
                horizontalLineToRelative(2.75f)
                verticalLineToRelative(-2.75f)
                horizontalLineToRelative(2.5f)
                verticalLineTo(21f)
                horizontalLineTo(21f)
                verticalLineToRelative(-2.75f)
                horizontalLineToRelative(-2.75f)
                verticalLineToRelative(-2.5f)
                close()
                moveToRelative(0f, 0f)
                verticalLineTo(13f)
                horizontalLineTo(21f)
                verticalLineToRelative(2.75f)
                horizontalLineToRelative(-2.75f)
                close()
            }
        }.build()
        return _QrCode24!!
    }

@Suppress("ObjectPropertyName")
private var _QrCode24: ImageVector? = null
