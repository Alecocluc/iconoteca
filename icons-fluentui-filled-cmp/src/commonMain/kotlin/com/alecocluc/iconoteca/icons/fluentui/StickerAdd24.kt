package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.StickerAdd24: ImageVector
    get() {
        if (_StickerAdd24 != null) {
            return _StickerAdd24!!
        }
        _StickerAdd24 = ImageVector.Builder(
            name = "StickerAdd24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.5f, 12f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 0f, 11f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 0f, -11f)
                close()
                moveToRelative(0f, 2f)
                horizontalLineToRelative(-0.09f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.4f, 0.4f)
                lineToRelative(-0.01f, 0.1f)
                verticalLineTo(17f)
                horizontalLineToRelative(-2.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.4f, 0.41f)
                verticalLineToRelative(0.18f)
                curveToRelative(0.04f, 0.2f, 0.2f, 0.36f, 0.4f, 0.4f)
                lineToRelative(0.1f, 0.01f)
                horizontalLineTo(17f)
                verticalLineToRelative(2.6f)
                curveToRelative(0.05f, 0.2f, 0.2f, 0.36f, 0.41f, 0.4f)
                horizontalLineToRelative(0.18f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.4f, -0.4f)
                lineToRelative(0.01f, -0.1f)
                verticalLineTo(18f)
                horizontalLineToRelative(2.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.4f, -0.41f)
                verticalLineToRelative(-0.18f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.4f, -0.4f)
                lineToRelative(-0.1f, -0.01f)
                horizontalLineTo(18f)
                verticalLineToRelative(-2.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.41f, -0.4f)
                horizontalLineToRelative(-0.09f)
                close()
                moveToRelative(0.25f, -11f)
                curveTo(19.55f, 3f, 21f, 4.46f, 21f, 6.25f)
                verticalLineToRelative(5.77f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, -9.5f, 2.96f)
                arcToRelative(4.78f, 4.78f, 0f, false, true, -2.32f, -0.84f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -0.86f, 1.23f)
                arcToRelative(6.3f, 6.3f, 0f, false, false, 2.77f, 1.08f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, 0.93f, 4.55f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 17.75f)
                verticalLineTo(6.25f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                horizontalLineToRelative(11.5f)
                close()
                moveTo(9f, 7.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, -2.5f)
                close()
                moveToRelative(6f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, -2.5f)
                close()
            }
        }.build()
        return _StickerAdd24!!
    }

@Suppress("ObjectPropertyName")
private var _StickerAdd24: ImageVector? = null
