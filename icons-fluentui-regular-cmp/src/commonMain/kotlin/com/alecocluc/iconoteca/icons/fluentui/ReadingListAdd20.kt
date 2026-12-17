package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ReadingListAdd20: ImageVector
    get() {
        if (_ReadingListAdd20 != null) {
            return _ReadingListAdd20!!
        }
        _ReadingListAdd20 = ImageVector.Builder(
            name = "ReadingListAdd20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 5.25f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 2.3f, -0.7f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.82f, -0.55f)
                arcToRelative(2.25f, 2.25f, 0f, true, false, -1.74f, 3.5f)
                horizontalLineTo(15.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(4.38f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.06f, 0f)
                arcTo(1.25f, 1.25f, 0f, false, true, 3f, 5.25f)
                close()
                moveTo(8.5f, 4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-9f)
                close()
                moveToRelative(-3f, 5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(5.84f)
                curveToRelative(0.9f, -0.63f, 1.98f, -1f, 3.16f, -1f)
                horizontalLineToRelative(-9f)
                close()
                moveToRelative(-3f, 2.5f)
                horizontalLineToRelative(7.39f)
                curveToRelative(-0.2f, 0.31f, -0.38f, 0.65f, -0.52f, 1f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                close()
                moveToRelative(3f, 2.5f)
                horizontalLineToRelative(3.52f)
                arcToRelative(5.57f, 5.57f, 0f, false, false, 0f, 1f)
                horizontalLineTo(5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                close()
                moveToRelative(13.5f, 0.5f)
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
        return _ReadingListAdd20!!
    }

@Suppress("ObjectPropertyName")
private var _ReadingListAdd20: ImageVector? = null
