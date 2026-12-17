package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PuzzlePieceShield20: ImageVector
    get() {
        if (_PuzzlePieceShield20 != null) {
            return _PuzzlePieceShield20!!
        }
        _PuzzlePieceShield20 = ImageVector.Builder(
            name = "PuzzlePieceShield20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 2f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                horizontalLineToRelative(2.5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineTo(8f)
                horizontalLineToRelative(-1f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 4f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineTo(13f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                horizontalLineTo(6.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 5f, 14.5f)
                verticalLineToRelative(-3.6f)
                lineToRelative(0.09f, 0.04f)
                curveToRelative(0.27f, 0.08f, 0.55f, 0.08f, 0.83f, 0f)
                arcToRelative(6.99f, 6.99f, 0f, false, false, 2.25f, -1.22f)
                arcTo(4.8f, 4.8f, 0f, false, false, 10f, 5.92f)
                verticalLineToRelative(-2.1f)
                curveToRelative(0f, -0.5f, -0.23f, -0.86f, -0.53f, -1.1f)
                arcTo(2f, 2f, 0f, false, true, 11f, 2f)
                close()
                moveToRelative(-5.88f, -0.04f)
                curveToRelative(0.2f, -0.19f, 0.56f, -0.19f, 0.76f, 0f)
                curveToRelative(0.5f, 0.49f, 1.48f, 1.26f, 2.68f, 1.41f)
                curveToRelative(0.24f, 0.04f, 0.44f, 0.22f, 0.44f, 0.44f)
                verticalLineToRelative(2.11f)
                curveTo(9f, 8.76f, 6.22f, 9.8f, 5.61f, 9.98f)
                arcToRelative(0.37f, 0.37f, 0f, false, true, -0.22f, 0f)
                curveTo(4.79f, 9.8f, 2f, 8.76f, 2f, 5.92f)
                verticalLineToRelative(-2.1f)
                curveToRelative(0f, -0.23f, 0.2f, -0.41f, 0.44f, -0.45f)
                arcToRelative(5.07f, 5.07f, 0f, false, false, 2.68f, -1.4f)
                close()
            }
        }.build()
        return _PuzzlePieceShield20!!
    }

@Suppress("ObjectPropertyName")
private var _PuzzlePieceShield20: ImageVector? = null
