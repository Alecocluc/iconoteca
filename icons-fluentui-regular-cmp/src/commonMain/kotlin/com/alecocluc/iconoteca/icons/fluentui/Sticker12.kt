package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Sticker12: ImageVector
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
                moveTo(5f, 4.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                close()
                moveToRelative(2.5f, 0.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                close()
                moveTo(1f, 3f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.15f, 0.35f)
                lineToRelative(-3f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.35f, 0.15f)
                horizontalLineTo(3f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(3f)
                close()
                moveToRelative(2f, -1f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(3f)
                verticalLineTo(8.01f)
                curveToRelative(-0.68f, 0f, -1.18f, -0.34f, -1.48f, -0.65f)
                arcToRelative(2.78f, 2.78f, 0f, false, true, -0.46f, -0.6f)
                verticalLineToRelative(-0.02f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.9f, -0.43f)
                lineToRelative(0.05f, 0.08f)
                curveToRelative(0.05f, 0.07f, 0.12f, 0.17f, 0.22f, 0.27f)
                curveToRelative(0.2f, 0.2f, 0.45f, 0.35f, 0.77f, 0.35f)
                curveToRelative(0.1f, 0f, 0.2f, -0.02f, 0.29f, -0.05f)
                arcTo(2f, 2f, 0f, false, true, 8f, 6f)
                horizontalLineToRelative(2f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(3f)
                close()
                moveToRelative(7f, 5f)
                horizontalLineTo(8f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(0.3f)
                lineTo(10f, 7.3f)
                verticalLineTo(7f)
                close()
            }
        }.build()
        return _Sticker12!!
    }

@Suppress("ObjectPropertyName")
private var _Sticker12: ImageVector? = null
