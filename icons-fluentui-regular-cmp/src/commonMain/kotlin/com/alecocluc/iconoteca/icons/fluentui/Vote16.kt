package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Vote16: ImageVector
    get() {
        if (_Vote16 != null) {
            return _Vote16!!
        }
        _Vote16 = ImageVector.Builder(
            name = "Vote16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.38f, 2.5f)
                arcToRelative(1f, 1f, 0f, false, true, 1.37f, -0.37f)
                lineTo(11f, 3.43f)
                arcToRelative(1f, 1f, 0f, false, true, 0.37f, 1.37f)
                lineTo(10.09f, 7f)
                horizontalLineTo(11f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(0.67f)
                arcToRelative(1f, 1f, 0f, false, true, -0.18f, -1.23f)
                lineTo(7.4f, 2.5f)
                close()
                moveTo(7.62f, 7f)
                horizontalLineToRelative(1.32f)
                lineToRelative(1.56f, -2.7f)
                lineTo(8.25f, 3f)
                lineTo(6.36f, 6.27f)
                lineTo(7.62f, 7f)
                close()
                moveToRelative(-3.1f, -2f)
                horizontalLineToRelative(0.26f)
                lineToRelative(-0.15f, 0.27f)
                arcToRelative(2f, 2f, 0f, false, false, -0.26f, 0.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.26f, 0.19f)
                lineTo(2.1f, 9f)
                horizontalLineTo(13.9f)
                lineToRelative(-2f, -2.8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.12f, -0.1f)
                lineToRelative(0.46f, -0.8f)
                lineToRelative(0.04f, -0.08f)
                curveToRelative(0.17f, 0.1f, 0.32f, 0.24f, 0.44f, 0.4f)
                lineToRelative(2.01f, 2.83f)
                curveToRelative(0.18f, 0.25f, 0.28f, 0.56f, 0.28f, 0.87f)
                verticalLineToRelative(3.18f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-11f)
                arcTo(1.5f, 1.5f, 0f, false, true, 1f, 12.5f)
                verticalLineTo(9.32f)
                curveToRelative(0f, -0.31f, 0.1f, -0.62f, 0.28f, -0.87f)
                lineToRelative(2.01f, -2.82f)
                curveToRelative(0.29f, -0.4f, 0.74f, -0.63f, 1.22f, -0.63f)
                close()
                moveTo(14f, 10f)
                horizontalLineTo(2f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(11f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineTo(10f)
                close()
            }
        }.build()
        return _Vote16!!
    }

@Suppress("ObjectPropertyName")
private var _Vote16: ImageVector? = null
