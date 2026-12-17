package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextPositionTight24: ImageVector
    get() {
        if (_TextPositionTight24 != null) {
            return _TextPositionTight24!!
        }
        _TextPositionTight24 = ImageVector.Builder(
            name = "TextPositionTight24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.75f, 3.75f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                horizontalLineToRelative(16.5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(3.75f)
                close()
                moveToRelative(12.12f, 5.5f)
                arcToRelative(4.27f, 4.27f, 0f, false, false, -5.87f, -2f)
                arcTo(4.27f, 4.27f, 0f, false, false, 7.75f, 11f)
                verticalLineToRelative(4.75f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(11f)
                arcToRelative(2.32f, 2.32f, 0f, false, true, 0.01f, -0.25f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 4.49f, 0.25f)
                verticalLineToRelative(4.75f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineTo(11f)
                arcToRelative(4.32f, 4.32f, 0f, false, false, -0.38f, -1.75f)
                close()
                moveToRelative(-12.12f, -2f)
                horizontalLineToRelative(4.58f)
                curveToRelative(-0.57f, 0.55f, -1.01f, 1.24f, -1.28f, 2f)
                horizontalLineToRelative(-3.3f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                close()
                moveToRelative(0f, 3.5f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-3f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                close()
                moveToRelative(0f, 3.5f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(1.5f)
                arcToRelative(2f, 2f, 0f, false, false, 0.06f, 0.5f)
                horizontalLineTo(3.75f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                close()
                moveToRelative(13.5f, 1.5f)
                arcToRelative(2f, 2f, 0f, false, true, -0.06f, 0.5f)
                horizontalLineToRelative(3.06f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(1.5f)
                close()
                moveToRelative(3f, -3f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                close()
                moveToRelative(0f, -3.5f)
                horizontalLineToRelative(-3.3f)
                arcToRelative(5.25f, 5.25f, 0f, false, false, -1.28f, -2f)
                horizontalLineToRelative(4.58f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                close()
                moveToRelative(-16.5f, 8.5f)
                horizontalLineToRelative(16.5f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(3.75f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                close()
            }
        }.build()
        return _TextPositionTight24!!
    }

@Suppress("ObjectPropertyName")
private var _TextPositionTight24: ImageVector? = null
