package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.QrCode: ImageVector
    get() {
        if (_QrCode != null) {
            return _QrCode!!
        }
        _QrCode = ImageVector.Builder(
            name = "QrCode",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(104f, 44f)
                horizontalLineTo(56f)
                arcTo(12f, 12f, 0f, false, false, 44f, 56f)
                verticalLineToRelative(48f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineToRelative(48f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(56f)
                arcTo(12f, 12f, 0f, false, false, 104f, 44f)
                close()
                moveToRelative(4f, 60f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(48f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
                moveToRelative(-4f, 36f)
                horizontalLineTo(56f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(48f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineToRelative(48f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(152f)
                arcTo(12f, 12f, 0f, false, false, 104f, 140f)
                close()
                moveToRelative(4f, 60f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(152f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(48f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
                moveTo(200f, 44f)
                horizontalLineTo(152f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(48f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineToRelative(48f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(56f)
                arcTo(12f, 12f, 0f, false, false, 200f, 44f)
                close()
                moveToRelative(4f, 60f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(152f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(48f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
                moveToRelative(-64f, 72f)
                verticalLineTo(144f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                verticalLineToRelative(32f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                close()
                moveToRelative(72f, -16f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(180f)
                verticalLineToRelative(44f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(144f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(28f)
                verticalLineTo(144f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                verticalLineToRelative(12f)
                horizontalLineToRelative(28f)
                arcTo(4f, 4f, 0f, false, true, 212f, 160f)
                close()
                moveToRelative(0f, 32f)
                verticalLineToRelative(16f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(192f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
            }
        }.build()
        return _QrCode!!
    }

@Suppress("ObjectPropertyName")
private var _QrCode: ImageVector? = null
