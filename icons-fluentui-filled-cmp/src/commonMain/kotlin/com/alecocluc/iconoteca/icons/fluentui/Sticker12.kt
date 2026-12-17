package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Sticker12: ImageVector
    get() {
        if (_Sticker12 != null) {
            return _Sticker12!!
        }
        _Sticker12 = ImageVector.Builder(
            name = "Sticker12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 1f)
                horizontalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(3f)
                horizontalLineTo(8f)
                arcToRelative(2f, 2f, 0f, false, false, -1.71f, 0.96f)
                arcToRelative(0.92f, 0.92f, 0f, false, true, -0.3f, 0.05f)
                curveToRelative(-0.31f, 0f, -0.57f, -0.16f, -0.76f, -0.35f)
                arcToRelative(1.79f, 1.79f, 0f, false, true, -0.28f, -0.37f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.9f, 0.44f)
                verticalLineToRelative(0.01f)
                lineToRelative(0.01f, 0.02f)
                arcToRelative(1.78f, 1.78f, 0f, false, false, 0.12f, 0.18f)
                curveToRelative(0.07f, 0.12f, 0.19f, 0.27f, 0.34f, 0.42f)
                curveToRelative(0.3f, 0.3f, 0.8f, 0.65f, 1.48f, 0.65f)
                verticalLineTo(11f)
                horizontalLineTo(3f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(3f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                close()
                moveToRelative(1.5f, 4f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                close()
                moveToRelative(3f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                close()
                moveTo(11f, 7f)
                horizontalLineTo(8f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.35f, -0.15f)
                lineToRelative(3f, -3f)
                arcTo(0.5f, 0.5f, 0f, false, false, 11f, 7.5f)
                verticalLineTo(7f)
                close()
            }
        }.build()
        return _Sticker12!!
    }

@Suppress("ObjectPropertyName")
private var _Sticker12: ImageVector? = null
