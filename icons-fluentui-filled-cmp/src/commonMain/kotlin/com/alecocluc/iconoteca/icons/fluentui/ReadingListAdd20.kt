package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ReadingListAdd20: ImageVector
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
                moveTo(3.5f, 5.5f)
                arcToRelative(1f, 1f, 0f, false, true, 1.84f, -0.56f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.24f, -0.83f)
                arcTo(2.5f, 2.5f, 0f, true, false, 4.6f, 8f)
                horizontalLineToRelative(10.67f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(4.5f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
                moveTo(9.75f, 4f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-7.5f)
                close()
                moveToRelative(-4f, 5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(4.98f)
                arcTo(5.48f, 5.48f, 0f, false, true, 14.5f, 9f)
                horizontalLineTo(5.75f)
                close()
                moveToRelative(-3f, 2.5f)
                horizontalLineToRelative(7.14f)
                curveToRelative(-0.3f, 0.46f, -0.53f, 0.96f, -0.68f, 1.5f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
                moveToRelative(3f, 2.5f)
                horizontalLineToRelative(3.27f)
                arcToRelative(5.57f, 5.57f, 0f, false, false, 0.07f, 1.5f)
                horizontalLineTo(5.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
                moveToRelative(13.25f, 0.5f)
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
                arcToRelative(0.5f, 0.5f, 0f, true, false, 1f, 0f)
                verticalLineTo(15f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                horizontalLineTo(15f)
                verticalLineToRelative(-1.5f)
                close()
            }
        }.build()
        return _ReadingListAdd20!!
    }

@Suppress("ObjectPropertyName")
private var _ReadingListAdd20: ImageVector? = null
