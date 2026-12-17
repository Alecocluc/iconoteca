package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CloudBeaker24: ImageVector
    get() {
        if (_CloudBeaker24 != null) {
            return _CloudBeaker24!!
        }
        _CloudBeaker24 = ImageVector.Builder(
            name = "CloudBeaker24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 5.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -4.5f, 4.29f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.74f, 0.71f)
                horizontalLineTo(6.5f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, 6f)
                horizontalLineToRelative(8.4f)
                lineToRelative(-0.85f, 1.5f)
                horizontalLineTo(6.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -0.42f, -8.98f)
                arcTo(6f, 6f, 0f, false, true, 18f, 10f)
                horizontalLineToRelative(-1.46f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.04f, -0.21f)
                arcTo(4.5f, 4.5f, 0f, false, false, 12f, 5.5f)
                close()
                moveToRelative(4.5f, 7f)
                horizontalLineToRelative(-0.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-0.75f)
                verticalLineToRelative(2.7f)
                curveToRelative(0f, 0.34f, 0.1f, 0.69f, 0.26f, 0.99f)
                lineToRelative(0.47f, 0.81f)
                horizontalLineToRelative(-5.46f)
                lineToRelative(0.47f, -0.81f)
                arcToRelative(2f, 2f, 0f, false, false, 0.26f, -1f)
                verticalLineTo(12.5f)
                close()
                moveToRelative(-2.3f, 7.26f)
                lineToRelative(1f, -1.76f)
                horizontalLineToRelative(6.6f)
                lineToRelative(1f, 1.76f)
                arcTo(1.5f, 1.5f, 0f, false, true, 21.5f, 22f)
                horizontalLineToRelative(-6f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.3f, -2.24f)
                close()
            }
        }.build()
        return _CloudBeaker24!!
    }

@Suppress("ObjectPropertyName")
private var _CloudBeaker24: ImageVector? = null
