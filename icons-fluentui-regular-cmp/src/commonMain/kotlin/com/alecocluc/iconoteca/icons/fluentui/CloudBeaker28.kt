package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CloudBeaker28: ImageVector
    get() {
        if (_CloudBeaker28 != null) {
            return _CloudBeaker28!!
        }
        _CloudBeaker28 = ImageVector.Builder(
            name = "CloudBeaker28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 6.5f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -5.5f, 5.28f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, 0.72f)
                horizontalLineTo(7.5f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(8.4f)
                lineToRelative(-0.85f, 1.5f)
                horizontalLineTo(7.5f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, -0.43f, -10.98f)
                arcTo(7f, 7f, 0f, false, true, 14f, 5f)
                horizontalLineToRelative(0.01f)
                arcTo(6.98f, 6.98f, 0f, false, true, 21f, 12f)
                horizontalLineToRelative(-1.5f)
                arcTo(5.5f, 5.5f, 0f, false, false, 14f, 6.5f)
                close()
                moveToRelative(2f, 7.25f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(23f)
                verticalLineToRelative(3.8f)
                arcToRelative(2f, 2f, 0f, false, false, 0.26f, 1f)
                lineToRelative(0.69f, 1.2f)
                horizontalLineToRelative(-6.9f)
                lineToRelative(0.69f, -1.2f)
                arcToRelative(2f, 2f, 0f, false, false, 0.26f, -0.99f)
                verticalLineTo(14.5f)
                horizontalLineToRelative(-1.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
                moveToRelative(0.2f, 8.25f)
                lineToRelative(-1f, 1.76f)
                arcTo(1.5f, 1.5f, 0f, false, false, 16.5f, 26f)
                horizontalLineToRelative(8f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.3f, -2.24f)
                lineToRelative(-1f, -1.76f)
                horizontalLineToRelative(-8.6f)
                close()
            }
        }.build()
        return _CloudBeaker28!!
    }

@Suppress("ObjectPropertyName")
private var _CloudBeaker28: ImageVector? = null
