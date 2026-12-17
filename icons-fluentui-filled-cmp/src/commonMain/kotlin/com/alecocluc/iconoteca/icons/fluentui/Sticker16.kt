package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Sticker16: ImageVector
    get() {
        if (_Sticker16 != null) {
            return _Sticker16!!
        }
        _Sticker16 = ImageVector.Builder(
            name = "Sticker16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.62f, 10f)
                curveToRelative(-0.1f, 0.16f, -0.22f, 0.3f, -0.35f, 0.44f)
                lineToRelative(-2.83f, 2.83f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -0.44f, 0.34f)
                verticalLineTo(11.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(2.12f)
                close()
                moveTo(14f, 4.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 11.5f, 2f)
                horizontalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 4.5f)
                verticalLineToRelative(7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 14f)
                horizontalLineToRelative(4.17f)
                lineToRelative(0.33f, -0.03f)
                verticalLineTo(11.42f)
                curveToRelative(-0.3f, 0.05f, -0.64f, 0.08f, -1f, 0.08f)
                arcToRelative(4.02f, 4.02f, 0f, false, true, -2.28f, -0.58f)
                arcToRelative(2.32f, 2.32f, 0f, false, true, -0.62f, -0.6f)
                lineToRelative(-0.05f, -0.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.23f, -0.67f)
                curveToRelative(0.24f, -0.12f, 0.57f, 0f, 0.66f, 0.22f)
                curveToRelative(0.02f, 0.01f, 0.04f, 0.05f, 0.05f, 0.07f)
                curveToRelative(0.05f, 0.06f, 0.14f, 0.15f, 0.29f, 0.24f)
                curveToRelative(0.28f, 0.2f, 0.8f, 0.42f, 1.72f, 0.42f)
                curveToRelative(0.5f, 0f, 0.93f, -0.07f, 1.3f, -0.17f)
                lineToRelative(0.01f, -0.03f)
                arcTo(2.5f, 2.5f, 0f, false, true, 11.5f, 9f)
                horizontalLineToRelative(2.48f)
                lineToRelative(0.02f, -0.33f)
                verticalLineTo(4.5f)
                close()
                moveTo(5.25f, 5.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                close()
                moveToRelative(4f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                close()
                moveTo(9f, 11.42f)
                verticalLineToRelative(0.08f)
                close()
            }
        }.build()
        return _Sticker16!!
    }

@Suppress("ObjectPropertyName")
private var _Sticker16: ImageVector? = null
