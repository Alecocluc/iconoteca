package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextDescriptionRtl24: ImageVector
    get() {
        if (_TextDescriptionRtl24 != null) {
            return _TextDescriptionRtl24!!
        }
        _TextDescriptionRtl24 = ImageVector.Builder(
            name = "TextDescriptionRtl24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 17f)
                horizontalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, false, -0.12f, 2f)
                horizontalLineTo(21f)
                arcToRelative(1f, 1f, 0f, false, false, 0.12f, -2f)
                horizontalLineTo(9f)
                horizontalLineToRelative(12f)
                close()
                moveToRelative(0f, -4f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, false, -0.12f, 2f)
                horizontalLineTo(21f)
                arcToRelative(1f, 1f, 0f, false, false, 0.12f, -2f)
                horizontalLineTo(3f)
                horizontalLineToRelative(18f)
                close()
                moveToRelative(0f, -4f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, false, -0.12f, 2f)
                horizontalLineTo(21f)
                arcToRelative(1f, 1f, 0f, false, false, 0.12f, -2f)
                horizontalLineTo(3f)
                horizontalLineToRelative(18f)
                close()
                moveToRelative(0f, -4f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, false, -0.12f, 2f)
                horizontalLineTo(21f)
                arcToRelative(1f, 1f, 0f, false, false, 0.12f, -2f)
                horizontalLineTo(3f)
                horizontalLineToRelative(18f)
                close()
            }
        }.build()
        return _TextDescriptionRtl24!!
    }

@Suppress("ObjectPropertyName")
private var _TextDescriptionRtl24: ImageVector? = null
