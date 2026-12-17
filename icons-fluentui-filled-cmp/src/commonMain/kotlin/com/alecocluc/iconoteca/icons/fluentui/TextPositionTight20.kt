package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextPositionTight20: ImageVector
    get() {
        if (_TextPositionTight20 != null) {
            return _TextPositionTight20!!
        }
        _TextPositionTight20 = ImageVector.Builder(
            name = "TextPositionTight20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.5f, 2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(13f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-13f)
                close()
                moveToRelative(0f, 12f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(13f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-13f)
                close()
                moveToRelative(6.5f, -8.5f)
                curveToRelative(-1.24f, 0f, -2.25f, 1f, -2.25f, 2.25f)
                verticalLineToRelative(5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-5f)
                arcToRelative(3.75f, 3.75f, 0f, true, true, 7.5f, 0f)
                verticalLineToRelative(5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-5f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                close()
                moveToRelative(-6.5f, 5.5f)
                horizontalLineToRelative(1.75f)
                verticalLineToRelative(1.5f)
                horizontalLineTo(3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
                moveToRelative(13f, 1.5f)
                horizontalLineToRelative(-1.75f)
                verticalLineToRelative(-1.5f)
                horizontalLineToRelative(1.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                close()
                moveToRelative(-1.75f, -4.5f)
                verticalLineToRelative(1.5f)
                horizontalLineToRelative(1.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-1.75f)
                close()
                moveToRelative(-8.62f, -3f)
                curveToRelative(-0.32f, 0.45f, -0.57f, 0.95f, -0.71f, 1.5f)
                horizontalLineTo(3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(2.63f)
                close()
                moveToRelative(10.37f, 1.5f)
                horizontalLineToRelative(-1.92f)
                arcToRelative(4.73f, 4.73f, 0f, false, false, -0.7f, -1.5f)
                horizontalLineToRelative(2.62f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                close()
                moveTo(5.25f, 8.75f)
                verticalLineToRelative(1.5f)
                horizontalLineTo(3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(1.75f)
                close()
            }
        }.build()
        return _TextPositionTight20!!
    }

@Suppress("ObjectPropertyName")
private var _TextPositionTight20: ImageVector? = null
