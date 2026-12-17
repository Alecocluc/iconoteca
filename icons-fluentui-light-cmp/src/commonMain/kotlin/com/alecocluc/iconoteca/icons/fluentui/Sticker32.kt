package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.Sticker32: ImageVector
    get() {
        if (_Sticker32 != null) {
            return _Sticker32!!
        }
        _Sticker32 = ImageVector.Builder(
            name = "Sticker32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 9f)
                arcToRelative(2f, 2f, 0f, true, true, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, -4f)
                close()
                moveToRelative(10f, 0f)
                arcToRelative(2f, 2f, 0f, true, true, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, -4f)
                close()
                moveToRelative(3.5f, -6f)
                arcTo(4.5f, 4.5f, 0f, false, true, 29f, 7.5f)
                verticalLineToRelative(9.6f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -1.32f, 3.18f)
                lineToRelative(-7.4f, 7.4f)
                arcTo(4.5f, 4.5f, 0f, false, true, 17.09f, 29f)
                horizontalLineTo(7.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 3f, 24.5f)
                verticalLineToRelative(-17f)
                arcTo(4.5f, 4.5f, 0f, false, true, 7.5f, 3f)
                horizontalLineToRelative(17f)
                close()
                moveToRelative(-17f, 1f)
                arcTo(3.5f, 3.5f, 0f, false, false, 4f, 7.5f)
                verticalLineToRelative(17f)
                arcTo(3.5f, 3.5f, 0f, false, false, 7.5f, 28f)
                horizontalLineTo(16f)
                verticalLineToRelative(-5.17f)
                arcToRelative(9.48f, 9.48f, 0f, false, true, -4.98f, -1.75f)
                arcToRelative(10.13f, 10.13f, 0f, false, true, -1.88f, -1.73f)
                lineToRelative(-0.03f, -0.04f)
                verticalLineToRelative(-0.01f)
                lineToRelative(0.39f, -0.3f)
                lineToRelative(-0.4f, 0.3f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.82f, -0.57f)
                arcToRelative(3.98f, 3.98f, 0f, false, false, 0.4f, 0.44f)
                arcTo(8.48f, 8.48f, 0f, false, false, 16f, 21.82f)
                verticalLineTo(21f)
                arcToRelative(5f, 5f, 0f, false, true, 5f, -5f)
                horizontalLineToRelative(7f)
                verticalLineTo(7.5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 24.5f, 4f)
                horizontalLineToRelative(-17f)
                close()
                moveTo(21f, 17f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(7f)
                horizontalLineToRelative(0.1f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 2.47f, -1.03f)
                lineToRelative(7.4f, -7.4f)
                arcTo(3.5f, 3.5f, 0f, false, false, 28f, 17.09f)
                verticalLineTo(17f)
                horizontalLineToRelative(-7f)
                close()
            }
        }.build()
        return _Sticker32!!
    }

@Suppress("ObjectPropertyName")
private var _Sticker32: ImageVector? = null
