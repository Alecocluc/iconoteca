package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Sticker20: ImageVector
    get() {
        if (_Sticker20 != null) {
            return _Sticker20!!
        }
        _Sticker20 = ImageVector.Builder(
            name = "Sticker20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.5f, 9f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
                moveToRelative(6f, -1f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
                moveTo(3f, 6f)
                verticalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(5.38f)
                arcToRelative(1.97f, 1.97f, 0f, false, false, 1.41f, -0.59f)
                lineToRelative(3.62f, -3.62f)
                arcToRelative(2f, 2f, 0f, false, false, 0.59f, -1.41f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                close()
                moveToRelative(13f, 0f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(-2.25f)
                curveToRelative(-1.2f, 0f, -2.24f, 0.78f, -2.6f, 1.86f)
                curveToRelative(-0.34f, 0.09f, -0.72f, 0.14f, -1.15f, 0.14f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -2.51f, -0.74f)
                arcToRelative(1.97f, 1.97f, 0f, false, true, -0.14f, -0.11f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                verticalLineToRelative(0.01f)
                lineToRelative(0.02f, 0.02f)
                arcToRelative(2f, 2f, 0f, false, false, 0.22f, 0.18f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 4.11f, 0.86f)
                verticalLineTo(16f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(6f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
                moveToRelative(-3.91f, 9.7f)
                arcToRelative(1f, 1f, 0f, false, true, -0.09f, 0.08f)
                verticalLineToRelative(-2.03f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(2.03f)
                lineToRelative(-0.07f, 0.09f)
                lineToRelative(-3.62f, 3.62f)
                close()
            }
        }.build()
        return _Sticker20!!
    }

@Suppress("ObjectPropertyName")
private var _Sticker20: ImageVector? = null
