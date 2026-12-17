package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Flowchart32: ImageVector
    get() {
        if (_Flowchart32 != null) {
            return _Flowchart32!!
        }
        _Flowchart32 = ImageVector.Builder(
            name = "Flowchart32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 3f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(4f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(5.27f)
                arcToRelative(2f, 2f, 0f, false, false, -0.41f, 0.32f)
                lineToRelative(-4f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 2.83f)
                lineToRelative(4f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, 2.83f, 0f)
                lineToRelative(4f, -4f)
                arcToRelative(2f, 2f, 0f, false, false, 0.32f, -0.42f)
                horizontalLineTo(19f)
                verticalLineToRelative(1f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(4f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineToRelative(-4f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineToRelative(-4f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-5.26f)
                arcToRelative(2f, 2f, 0f, false, false, -0.32f, -0.41f)
                lineToRelative(-4f, -4f)
                arcToRelative(2f, 2f, 0f, false, false, -0.42f, -0.32f)
                verticalLineTo(13f)
                horizontalLineToRelative(1f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineTo(6f)
                close()
            }
        }.build()
        return _Flowchart32!!
    }

@Suppress("ObjectPropertyName")
private var _Flowchart32: ImageVector? = null
