package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextDescriptionLtr24: ImageVector
    get() {
        if (_TextDescriptionLtr24 != null) {
            return _TextDescriptionLtr24!!
        }
        _TextDescriptionLtr24 = ImageVector.Builder(
            name = "TextDescriptionLtr24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.75f, 17f)
                horizontalLineToRelative(12.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, 1.5f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, -1.5f)
                horizontalLineToRelative(12.6f)
                horizontalLineToRelative(-12.5f)
                close()
                moveToRelative(0f, -4f)
                horizontalLineToRelative(18.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, 1.5f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, -1.5f)
                horizontalLineToRelative(18.6f)
                horizontalLineToRelative(-18.5f)
                close()
                moveToRelative(0f, -4f)
                horizontalLineToRelative(18.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, 1.5f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, -1.5f)
                horizontalLineToRelative(18.6f)
                horizontalLineToRelative(-18.5f)
                close()
                moveToRelative(0f, -4f)
                horizontalLineToRelative(18.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, 1.5f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, -1.5f)
                horizontalLineToRelative(18.6f)
                horizontalLineToRelative(-18.5f)
                close()
            }
        }.build()
        return _TextDescriptionLtr24!!
    }

@Suppress("ObjectPropertyName")
private var _TextDescriptionLtr24: ImageVector? = null
