package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextDensity24: ImageVector
    get() {
        if (_TextDensity24 != null) {
            return _TextDensity24!!
        }
        _TextDensity24 = ImageVector.Builder(
            name = "TextDensity24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.25f, 2f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(18.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(2.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveTo(10f, 5f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineTo(10f)
                verticalLineTo(5f)
                close()
                moveToRelative(0f, 4f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineTo(10f)
                verticalLineTo(9f)
                close()
                moveToRelative(0f, 4f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineTo(10f)
                verticalLineTo(13f)
                close()
                moveToRelative(0f, 4f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineTo(10f)
                verticalLineTo(17f)
                close()
                moveToRelative(9.75f, 1f)
                horizontalLineTo(14.5f)
                verticalLineToRelative(-1.5f)
                horizontalLineToRelative(5.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(14.5f)
                verticalLineToRelative(-1.5f)
                horizontalLineToRelative(5.25f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 0f, 4.5f)
                close()
                moveToRelative(0f, -7.5f)
                horizontalLineTo(14.5f)
                verticalLineTo(9f)
                horizontalLineToRelative(5.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(14.5f)
                verticalLineTo(6f)
                horizontalLineToRelative(5.25f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 0f, 4.5f)
                close()
            }
        }.build()
        return _TextDensity24!!
    }

@Suppress("ObjectPropertyName")
private var _TextDensity24: ImageVector? = null
