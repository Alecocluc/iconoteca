package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Sticker32: ImageVector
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
                verticalLineToRelative(9.55f)
                curveToRelative(0f, 0.22f, -0.02f, 0.43f, -0.05f, 0.65f)
                arcToRelative(1f, 1f, 0f, false, true, -0.28f, 1.04f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -0.99f, 1.5f)
                lineToRelative(-7.45f, 7.44f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -1.49f, 0.99f)
                arcToRelative(1f, 1f, 0f, false, true, -1.04f, 0.28f)
                curveToRelative(-0.22f, 0.03f, -0.43f, 0.05f, -0.65f, 0.05f)
                horizontalLineTo(7.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 3f, 24.5f)
                verticalLineToRelative(-17f)
                arcTo(4.5f, 4.5f, 0f, false, true, 7.5f, 3f)
                horizontalLineToRelative(17f)
                close()
                moveToRelative(-17f, 2f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5f, 7.5f)
                verticalLineToRelative(17f)
                arcTo(2.5f, 2.5f, 0f, false, false, 7.5f, 27f)
                horizontalLineTo(17f)
                verticalLineToRelative(-3.79f)
                horizontalLineToRelative(-0.5f)
                curveToRelative(-2.43f, -0.09f, -4.2f, -0.78f, -5.4f, -1.5f)
                arcToRelative(8.05f, 8.05f, 0f, false, true, -1.9f, -1.62f)
                arcToRelative(1f, 1f, 0f, false, true, 1.6f, -1.2f)
                curveToRelative(0.1f, 0.06f, 0.2f, 0.23f, 0.28f, 0.31f)
                curveToRelative(0.22f, 0.21f, 0.57f, 0.5f, 1.06f, 0.8f)
                arcToRelative(9.06f, 9.06f, 0f, false, false, 4.44f, 1.2f)
                lineToRelative(0.48f, 0.01f)
                arcTo(5f, 5f, 0f, false, true, 22f, 17f)
                horizontalLineToRelative(5f)
                verticalLineTo(7.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 24.5f, 5f)
                horizontalLineToRelative(-17f)
                close()
                moveTo(22f, 19f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(4.09f)
                lineTo(26.09f, 19f)
                horizontalLineTo(22f)
                close()
            }
        }.build()
        return _Sticker32!!
    }

@Suppress("ObjectPropertyName")
private var _Sticker32: ImageVector? = null
