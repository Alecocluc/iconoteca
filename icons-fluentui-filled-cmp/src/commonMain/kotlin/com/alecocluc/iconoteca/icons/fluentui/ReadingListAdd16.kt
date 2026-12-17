package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ReadingListAdd16: ImageVector
    get() {
        if (_ReadingListAdd16 != null) {
            return _ReadingListAdd16!!
        }
        _ReadingListAdd16 = ImageVector.Builder(
            name = "ReadingListAdd16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.5f, 3.88f)
                arcToRelative(0.61f, 0.61f, 0f, false, true, 1.13f, -0.34f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.24f, -0.83f)
                arcToRelative(2.11f, 2.11f, 0f, true, false, -2.09f, 3.26f)
                curveToRelative(0.07f, 0.02f, 0.15f, 0.03f, 0.22f, 0.03f)
                horizontalLineToRelative(3.34f)
                arcToRelative(5.47f, 5.47f, 0f, false, true, 4.72f, -0.78f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.72f)
                horizontalLineTo(4.11f)
                arcToRelative(0.61f, 0.61f, 0f, false, true, -0.61f, -0.62f)
                close()
                moveTo(4.75f, 7f)
                horizontalLineToRelative(1.5f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -0.88f, 1.5f)
                horizontalLineToRelative(-0.62f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
                moveToRelative(-2f, 2.5f)
                horizontalLineToRelative(2.34f)
                arcToRelative(5.53f, 5.53f, 0f, false, false, -0.07f, 1.5f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
                moveToRelative(2f, 2.5f)
                horizontalLineToRelative(0.46f)
                curveToRelative(0.15f, 0.54f, 0.38f, 1.04f, 0.68f, 1.5f)
                horizontalLineTo(4.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
                moveToRelative(3f, -10f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, 1.5f)
                horizontalLineToRelative(5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-5.5f)
                close()
                moveTo(15f, 10.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-4f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineTo(10f)
                horizontalLineTo(8.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(10f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 1f, 0f)
                verticalLineTo(11f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(11f)
                verticalLineTo(8.5f)
                close()
            }
        }.build()
        return _ReadingListAdd16!!
    }

@Suppress("ObjectPropertyName")
private var _ReadingListAdd16: ImageVector? = null
