package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Sticker24: ImageVector
    get() {
        if (_Sticker24 != null) {
            return _Sticker24!!
        }
        _Sticker24 = ImageVector.Builder(
            name = "Sticker24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.75f, 3f)
                curveTo(19.55f, 3f, 21f, 4.46f, 21f, 6.25f)
                verticalLineToRelative(6.88f)
                curveToRelative(0f, 0.6f, -0.24f, 1.17f, -0.66f, 1.59f)
                lineToRelative(-5.62f, 5.62f)
                curveToRelative(-0.42f, 0.42f, -1f, 0.66f, -1.6f, 0.66f)
                horizontalLineTo(6.26f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 17.75f)
                verticalLineTo(6.25f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                horizontalLineToRelative(11.5f)
                close()
                moveToRelative(0f, 1.5f)
                horizontalLineTo(6.25f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineToRelative(11.5f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineTo(13f)
                verticalLineToRelative(-3.06f)
                curveToRelative(-0.22f, 0.03f, -0.45f, 0.05f, -0.67f, 0.06f)
                lineToRelative(-0.33f, 0.01f)
                arcToRelative(6.33f, 6.33f, 0f, false, true, -3.68f, -1.14f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0.86f, -1.23f)
                arcToRelative(5.05f, 5.05f, 0f, false, false, 4.15f, 0.7f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 2.7f, -1.83f)
                lineToRelative(0.22f, -0.01f)
                horizontalLineToRelative(3.25f)
                verticalLineTo(6.25f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                close()
                moveToRelative(0.69f, 10f)
                horizontalLineToRelative(-2.19f)
                curveToRelative(-0.92f, 0f, -1.67f, 0.7f, -1.74f, 1.6f)
                verticalLineToRelative(0.15f)
                lineToRelative(-0.01f, 2.19f)
                lineToRelative(3.94f, -3.94f)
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
        return _Sticker24!!
    }

@Suppress("ObjectPropertyName")
private var _Sticker24: ImageVector? = null
