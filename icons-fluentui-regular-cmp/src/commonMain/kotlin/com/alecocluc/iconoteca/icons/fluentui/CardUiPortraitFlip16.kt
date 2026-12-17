package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CardUiPortraitFlip16: ImageVector
    get() {
        if (_CardUiPortraitFlip16 != null) {
            return _CardUiPortraitFlip16!!
        }
        _CardUiPortraitFlip16 = ImageVector.Builder(
            name = "CardUiPortraitFlip16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 3f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(-0.5f)
                curveToRelative(-0.18f, 0f, -0.34f, 0.03f, -0.5f, 0.09f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(3.09f)
                arcTo(1.5f, 1.5f, 0f, false, false, 3.5f, 6f)
                horizontalLineTo(3f)
                verticalLineTo(3f)
                close()
                moveToRelative(9f, 8.31f)
                curveToRelative(0.36f, -0.14f, 0.7f, -0.3f, 1f, -0.46f)
                verticalLineTo(13f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineToRelative(-2.15f)
                curveToRelative(0.3f, 0.17f, 0.64f, 0.32f, 1f, 0.46f)
                verticalLineTo(13f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-1.69f)
                close()
                moveTo(1.5f, 7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-0.58f)
                curveToRelative(0.17f, 0.15f, 0.36f, 0.32f, 0.58f, 0.48f)
                arcTo(8.8f, 8.8f, 0f, false, false, 8f, 11f)
                arcToRelative(8.8f, 8.8f, 0f, false, false, 5.43f, -1.6f)
                curveToRelative(0.21f, -0.16f, 0.4f, -0.33f, 0.57f, -0.48f)
                verticalLineToRelative(0.58f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(1f)
                curveToRelative(-0.18f, 0.19f, -0.4f, 0.4f, -0.68f, 0.6f)
                arcTo(7.81f, 7.81f, 0f, false, true, 8f, 10f)
                curveToRelative(-2.4f, 0f, -3.91f, -0.71f, -4.83f, -1.4f)
                curveToRelative(-0.27f, -0.2f, -0.5f, -0.41f, -0.67f, -0.6f)
                horizontalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(4f, -2.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveToRelative(0.5f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(6f)
                close()
            }
        }.build()
        return _CardUiPortraitFlip16!!
    }

@Suppress("ObjectPropertyName")
private var _CardUiPortraitFlip16: ImageVector? = null
