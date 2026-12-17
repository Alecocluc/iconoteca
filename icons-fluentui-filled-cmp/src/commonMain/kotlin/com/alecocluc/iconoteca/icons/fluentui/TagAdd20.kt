package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TagAdd20: ImageVector
    get() {
        if (_TagAdd20 != null) {
            return _TagAdd20!!
        }
        _TagAdd20 = ImageVector.Builder(
            name = "TagAdd20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 4.03f)
                arcToRelative(2f, 2f, 0f, false, false, -1.98f, -2f)
                lineTo(11.12f, 2f)
                arcToRelative(2f, 2f, 0f, false, false, -1.42f, 0.59f)
                lineTo(3.02f, 9.25f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 2.83f)
                lineToRelative(4.95f, 4.95f)
                arcToRelative(2f, 2f, 0f, false, false, 1.95f, 0.51f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 7.8f, -7.5f)
                arcToRelative(2f, 2f, 0f, false, false, 0.3f, -1.06f)
                lineTo(18f, 4.03f)
                close()
                moveTo(14f, 7f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 2f)
                close()
                moveToRelative(5f, 7.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-4f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineTo(14f)
                horizontalLineToRelative(-1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(14f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(15f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(15f)
                verticalLineToRelative(-1.5f)
                close()
            }
        }.build()
        return _TagAdd20!!
    }

@Suppress("ObjectPropertyName")
private var _TagAdd20: ImageVector? = null
