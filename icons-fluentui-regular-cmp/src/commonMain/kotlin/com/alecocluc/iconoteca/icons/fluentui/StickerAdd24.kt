package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.StickerAdd24: ImageVector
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
                curveToRelative(-0.46f, -0.3f, -0.97f, -0.53f, -1.5f, -0.7f)
                verticalLineTo(6.24f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineTo(6.25f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineToRelative(11.5f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(5.06f)
                curveToRelative(0.18f, 0.53f, 0.42f, 1.04f, 0.71f, 1.5f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 17.75f)
                verticalLineTo(6.25f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                horizontalLineToRelative(11.5f)
                close()
                moveTo(9.18f, 14.14f)
                curveToRelative(0.7f, 0.49f, 1.48f, 0.77f, 2.32f, 0.85f)
                curveToRelative(-0.19f, 0.46f, -0.33f, 0.95f, -0.42f, 1.46f)
                curveToRelative(-0.99f, -0.14f, -1.91f, -0.5f, -2.76f, -1.08f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0.86f, -1.23f)
                close()
                moveTo(9f, 7.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -2.5f)
                close()
                moveToRelative(6f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -2.5f)
                close()
            }
        }.build()
        return _StickerAdd24!!
    }

@Suppress("ObjectPropertyName")
private var _StickerAdd24: ImageVector? = null
