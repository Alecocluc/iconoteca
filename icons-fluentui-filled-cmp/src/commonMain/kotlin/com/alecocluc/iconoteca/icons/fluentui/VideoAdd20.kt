package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VideoAdd20: ImageVector
    get() {
        if (_VideoAdd20 != null) {
            return _VideoAdd20!!
        }
        _VideoAdd20 = ImageVector.Builder(
            name = "VideoAdd20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 6f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(5f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(6f)
                arcToRelative(3f, 3f, 0f, false, true, -2.01f, 2.83f)
                lineToRelative(0.01f, -0.33f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -9f, -4.24f)
                verticalLineTo(6f)
                close()
                moveToRelative(14.04f, 7.78f)
                lineTo(14f, 12.37f)
                verticalLineTo(5.63f)
                lineToRelative(2.04f, -1.4f)
                curveToRelative(0.83f, -0.58f, 1.96f, 0.01f, 1.96f, 1.02f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 1f, -1.13f, 1.6f, -1.96f, 1.03f)
                close()
                moveTo(10f, 14.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-4f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineTo(14f)
                horizontalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(5f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(15f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(6f)
                verticalLineToRelative(-1.5f)
                close()
            }
        }.build()
        return _VideoAdd20!!
    }

@Suppress("ObjectPropertyName")
private var _VideoAdd20: ImageVector? = null
