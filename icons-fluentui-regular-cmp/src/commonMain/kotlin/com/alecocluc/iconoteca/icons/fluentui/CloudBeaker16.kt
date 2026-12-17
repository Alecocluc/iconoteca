package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CloudBeaker16: ImageVector
    get() {
        if (_CloudBeaker16 != null) {
            return _CloudBeaker16!!
        }
        _CloudBeaker16 = ImageVector.Builder(
            name = "CloudBeaker16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 6f)
                arcToRelative(3f, 3f, 0f, false, true, 5.83f, -1f)
                horizontalLineToRelative(1.04f)
                arcToRelative(4f, 4f, 0f, false, false, -7.84f, 0.5f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 0.22f, 6.5f)
                horizontalLineToRelative(4.53f)
                lineToRelative(0.52f, -1f)
                horizontalLineTo(4.25f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 0f, -4.5f)
                horizontalLineToRelative(0.25f)
                arcTo(0.5f, 0.5f, 0f, false, false, 5f, 6f)
                close()
                moveToRelative(9f, 3.4f)
                arcToRelative(2f, 2f, 0f, false, false, 0.22f, 0.92f)
                lineToRelative(0.35f, 0.68f)
                horizontalLineToRelative(-4.14f)
                lineToRelative(0.34f, -0.67f)
                arcToRelative(2f, 2f, 0f, false, false, 0.23f, -0.92f)
                verticalLineTo(7f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(14f)
                verticalLineToRelative(2.4f)
                close()
                moveTo(9.9f, 12f)
                lineToRelative(-0.79f, 1.54f)
                arcTo(1f, 1f, 0f, false, false, 10f, 15f)
                horizontalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, false, false, 0.88f, -1.46f)
                lineToRelative(-0.8f, -1.54f)
                horizontalLineTo(9.92f)
                close()
            }
        }.build()
        return _CloudBeaker16!!
    }

@Suppress("ObjectPropertyName")
private var _CloudBeaker16: ImageVector? = null
