package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Sticker24: ImageVector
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
                verticalLineTo(13f)
                horizontalLineToRelative(-4.96f)
                curveToRelative(-1.2f, 0.08f, -2.22f, 0.81f, -2.72f, 1.84f)
                arcToRelative(5.05f, 5.05f, 0f, false, true, -4.14f, -0.7f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -0.86f, 1.23f)
                arcToRelative(6.33f, 6.33f, 0f, false, false, 4.35f, 1.1f)
                lineToRelative(0.33f, -0.03f)
                verticalLineTo(21f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 17.75f)
                verticalLineTo(6.25f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                horizontalLineToRelative(11.5f)
                close()
                moveToRelative(2.6f, 11.72f)
                lineToRelative(-5.63f, 5.62f)
                lineToRelative(-0.22f, 0.2f)
                verticalLineTo(16.1f)
                curveToRelative(0.08f, -0.85f, 0.75f, -1.53f, 1.6f, -1.6f)
                lineToRelative(0.15f, -0.01f)
                horizontalLineToRelative(4.28f)
                lineToRelative(-0.19f, 0.22f)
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
        return _Sticker24!!
    }

@Suppress("ObjectPropertyName")
private var _Sticker24: ImageVector? = null
